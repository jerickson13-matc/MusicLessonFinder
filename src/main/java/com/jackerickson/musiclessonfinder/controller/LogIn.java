package com.jackerickson.musiclessonfinder.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Properties;

/**
 * Begins the authentication process by sending the user to the AWS Cognito hosted login page.
 */
@WebServlet(
        urlPatterns = {"/logIn"}
)
public class LogIn extends HttpServlet {
    Properties properties;
    private final Logger logger = LogManager.getLogger(this.getClass());
    public static String CLIENT_ID;
    public static String LOGIN_URL;
    public static String REDIRECT_URL;

    /**
     * Loads the Cognito settings needed to build the login URL.
     *
     * @throws ServletException if the Cognito properties were not loaded at startup
     */
    @Override
    public void init() throws ServletException {
        super.init();
        loadProperties();
    }

    /**
     * Retrieves Cognito configuration loaded during application startup.
     *
     * @throws ServletException if Cognito properties are unavailable
     */
    private void loadProperties() throws ServletException {

        properties = (Properties) getServletContext().getAttribute("cognitoProperties");

        if (properties == null) {
            throw new ServletException("Cognito properties were not initialized");
        }

        CLIENT_ID = properties.getProperty("client.id");
        LOGIN_URL = properties.getProperty("loginURL");
        REDIRECT_URL = properties.getProperty("redirectURL");
    }

    /**
     * Route to the aws-hosted cognito login page.
     *
     * @param req servlet request
     * @param resp servlet response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (LOGIN_URL == null) {
            req.setAttribute("errorMessage", "Login is temporarily unavailable.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }
        String url = LOGIN_URL + "?response_type=code&client_id=" + CLIENT_ID + "&redirect_uri=" + REDIRECT_URL;
        resp.sendRedirect(url);
    }
}