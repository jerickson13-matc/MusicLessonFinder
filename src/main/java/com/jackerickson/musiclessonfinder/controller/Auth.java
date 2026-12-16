package com.jackerickson.musiclessonfinder.controller;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jackerickson.musiclessonfinder.auth.*;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.commons.io.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Handles the redirect back from AWS Cognito after login. Exchanges the
 * authorization code for tokens, validates the ID token, and stores the
 * user in the session.
 *
 * Inspired by: https://stackoverflow.com/questions/52144721/how-to-get-access-token-using-client-credentials-using-java-code
 */
@WebServlet(
        urlPatterns = {"/auth"}
)
public class Auth extends HttpServlet {
    Properties properties;
    String CLIENT_ID;
    String CLIENT_SECRET;
    String OAUTH_URL;
    String LOGIN_URL;
    String REDIRECT_URL;
    String REGION;
    String POOL_ID;
    Keys jwks;

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Loads the Cognito settings and the keys used to verify login tokens.
     *
     * @throws ServletException if the Cognito properties were not loaded at startup
     */
    @Override
    public void init() throws ServletException {
        super.init();
        loadProperties();
        loadKey();
    }

    /**
     * Gets the auth code from the request and exchanges it for a token containing user info.
     * Finds or creates the matching user, saves them in the session, and redirects new users
     * to choose an account type and returning users to the home page.
     *
     * @param req servlet request
     * @param resp servlet response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String authCode = req.getParameter("code");

        if (authCode == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errorMessage", "Unable to complete login. No authorization code was received.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        } else {
            HttpRequest authRequest = buildAuthRequest(authCode);
            try {
                TokenResponse tokenResponse = getToken(authRequest);
                DecodedJWT jwt = validate(tokenResponse);

                String cognitoSub = jwt.getSubject();

                GenericDao<User> userDao = new GenericDao<>(User.class);

                // Look for an existing user with this Cognito sub.
                List<User> users = userDao.getByPropertyEqual("cognitoSub", cognitoSub);
                User user = users.isEmpty() ? null : users.get(0);

                long userId;

                // Create a user only if they don't already exist.
                if (user == null) {
                    User newUser = new User();
                    newUser.setCognitoSub(cognitoSub);

                    userId = userDao.insert(newUser);
                } else {
                    userId = user.getId();
                }

                // Remember the database user ID after login.
                req.getSession().setAttribute("userId", userId);
                req.getSession().setAttribute("cognitoSub", cognitoSub);

                // Remember the account type so the nav can link to the right profile.
                if (user != null && user.getStudent() != null) {
                    req.getSession().setAttribute("accountType", "student");
                } else if (user != null && user.getTeacher() != null) {
                    req.getSession().setAttribute("accountType", "teacher");
                }
                req.setAttribute("userName",
                        jwt.getClaim("cognito:username").asString());

                // New users or users who haven't completed registration
                // need to choose an account type.
                if (user == null || (user.getStudent() == null
                        && user.getTeacher() == null)) {

                    resp.sendRedirect(req.getContextPath() + "/chooseAccountType.jsp");

                } else {

                    // Returning users with profiles go to the homepage.
                    resp.sendRedirect(req.getContextPath() + "/");
                }

                return;

            } catch (IOException e) {
                logger.error("Error getting or validating the token: " + e.getMessage(), e);
                resp.setStatus(HttpServletResponse.SC_BAD_GATEWAY);
                req.setAttribute("errorMessage", "Unable to communicate with Cognito. Please try again.");
                req.getRequestDispatcher("/error.jsp").forward(req, resp);
                return;
            } catch (InterruptedException e) {
                logger.error("Error getting token from Cognito oauth url " + e.getMessage(), e);
                resp.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
                req.setAttribute("errorMessage", "Login service is temporarily unavailable. Please try again.");
                req.getRequestDispatcher("/error.jsp").forward(req, resp);
                return;
            }
        }
    }

    /**
     * Sends the request for a token to Cognito and maps the response
     * @param authRequest the request to the oauth2/token url in cognito
     * @return response from the oauth2/token endpoint which should include id token, access token and refresh token
     * @throws IOException
     * @throws InterruptedException
     */
    private TokenResponse getToken(HttpRequest authRequest) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<?> response = null;

        response = client.send(authRequest, HttpResponse.BodyHandlers.ofString());


        logger.debug("Response headers: " + response.headers().toString());

        ObjectMapper mapper = new ObjectMapper();
        TokenResponse tokenResponse = mapper.readValue(response.body().toString(), TokenResponse.class);

        return tokenResponse;

    }

    /**
     * Get values out of the header to verify the token is legit. If it is legit, get the claims from it, such
     * as username.
     *
     * @param tokenResponse the tokens returned by Cognito
     * @return the verified ID token
     * @throws IOException if no matching key is found or the public key cannot be created
     */
    private DecodedJWT validate(TokenResponse tokenResponse) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        CognitoTokenHeader tokenHeader = mapper.readValue(CognitoJWTParser.getHeader(tokenResponse.getIdToken()).toString(), CognitoTokenHeader.class);

        // Header should have kid and alg- https://docs.aws.amazon.com/cognito/latest/developerguide/amazon-cognito-user-pools-using-the-id-token.html
        String keyId = tokenHeader.getKid();
        String alg = tokenHeader.getAlg();

        // Use Key's N and E
        // Select the correct key using the token's key ID.
        KeysItem key;

        if (keyId.equals(jwks.getKeys().get(0).getKid())) {
            key = jwks.getKeys().get(0);
        } else if (keyId.equals(jwks.getKeys().get(1).getKid())) {
            key = jwks.getKeys().get(1);
        } else {
            throw new IOException("No matching Cognito key found.");
        }
        BigInteger modulus = new BigInteger(1, org.apache.commons.codec.binary.Base64.decodeBase64(key.getN()));
        BigInteger exponent = new BigInteger(1, org.apache.commons.codec.binary.Base64.decodeBase64(key.getE()));

        // Create a public key
        PublicKey publicKey = null;
        try {
            publicKey = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(modulus, exponent));
        } catch (InvalidKeySpecException e) {
            logger.error("Invalid Key Error " + e.getMessage(), e);
            throw new IOException("Unable to create Cognito public key.", e);
        } catch (NoSuchAlgorithmException e) {
            logger.error("Algorithm Error " + e.getMessage(), e);
            throw new IOException("Unable to create Cognito public Key.", e);
        }

        // get an algorithm instance
        Algorithm algorithm = Algorithm.RSA256((RSAPublicKey) publicKey, null);

        // Verify ISS field of the token to make sure it's from the Cognito source
        String iss = String.format("https://cognito-idp.%s.amazonaws.com/%s", REGION, POOL_ID);

        JWTVerifier verifier = JWT.require(algorithm)
                .withIssuer(iss)
                .withClaim("token_use", "id") // make sure you're verifying id token
                .build();

        // Verify the token
        DecodedJWT jwt = verifier.verify(tokenResponse.getIdToken());
        String userName = jwt.getClaim("cognito:username").asString();
        logger.debug("here's the username: " + userName);

        logger.debug("here are all the available claims: " + jwt.getClaims());
        return jwt;
    }

    /** Create the auth url and use it to build the request.
     *
     * @param authCode auth code received from Cognito as part of the login process
     * @return the constructed oauth request
     */
    private HttpRequest buildAuthRequest(String authCode) {
        String keys = CLIENT_ID + ":" + CLIENT_SECRET;

        HashMap<String, String> parameters = new HashMap<>();
        parameters.put("grant_type", "authorization_code");
        parameters.put("client-secret", CLIENT_SECRET);
        parameters.put("client_id", CLIENT_ID);
        parameters.put("code", authCode);
        parameters.put("redirect_uri", REDIRECT_URL);

        String form = parameters.keySet().stream()
                .map(key -> key + "=" + URLEncoder.encode(parameters.get(key), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));

        String encoding = Base64.getEncoder().encodeToString(keys.getBytes());

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(OAUTH_URL))
                .headers("Content-Type", "application/x-www-form-urlencoded", "Authorization", "Basic " + encoding)
                .POST(HttpRequest.BodyPublishers.ofString(form)).build();
        return request;
    }

    /**
     * Gets the JSON Web Key Set (JWKS) for the user pool from cognito and loads it
     * into objects for easier use.
     *
     * JSON Web Key Set (JWKS) location: https://cognito-idp.{region}.amazonaws.com/{userPoolId}/.well-known/jwks.json
     * Demo url: https://cognito-idp.us-east-2.amazonaws.com/us-east-2_XaRYHsmKB/.well-known/jwks.json
     *
     * @see Keys
     * @see KeysItem
     */
    private void loadKey() {
        ObjectMapper mapper = new ObjectMapper();

        try {
            URL jwksURL = new URL(String.format("https://cognito-idp.%s.amazonaws.com/%s/.well-known/jwks.json", REGION, POOL_ID));
            File jwksFile = new File("jwks.json");
            FileUtils.copyURLToFile(jwksURL, jwksFile);
            jwks = mapper.readValue(jwksFile, Keys.class);
        } catch (IOException ioException) {
            logger.error("Cannot load json..." + ioException.getMessage(), ioException);
        } catch (Exception e) {
            logger.error("Error loading json" + e.getMessage(), e);
        }
    }

    /**
     * Retrieves Cognito configuration loaded during application startup.
     *
     * @throws ServletException if Cognito properties are unavailable
     */
    private void loadProperties() throws ServletException{

        properties = (Properties) getServletContext().getAttribute("cognitoProperties");

        if (properties == null) {
            throw new ServletException("Cognito properties were not initialized");
        }

        CLIENT_ID = properties.getProperty("client.id");
        CLIENT_SECRET = properties.getProperty("client.secret");
        OAUTH_URL = properties.getProperty("oauthURL");
        LOGIN_URL = properties.getProperty("loginURL");
        REDIRECT_URL = properties.getProperty("redirectURL");
        REGION = properties.getProperty("region");
        POOL_ID = properties.getProperty("poolId");
    }
}