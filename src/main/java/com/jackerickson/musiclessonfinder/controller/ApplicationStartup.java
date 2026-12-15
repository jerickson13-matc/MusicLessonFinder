package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.persistence.GeocodioDao;
import com.jackerickson.musiclessonfinder.util.PropertiesLoader;
import com.jackerickson.musiclessonfinder.entity.Instrument;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.util.Properties;

/**
 * Initializes application resources when Tomcat starts.
 */
@WebServlet(urlPatterns = "/startup", loadOnStartup = 1)
public class ApplicationStartup extends HttpServlet implements PropertiesLoader {

    private static final Logger logger = LogManager.getLogger(ApplicationStartup.class);

    /**
     * Loads Geocodio configuration once at application startup.
     *
     * @throws ServletException if initialization fails
     */
    @Override
    public void init() throws ServletException {
        try {
            Properties properties = loadProperties("/application.properties");

            String apiKey = properties.getProperty("geocodio.api.key");
            String baseUrl = properties.getProperty("geocodio.api.url");

            if (apiKey == null || apiKey.isEmpty()
                    || baseUrl == null || baseUrl.isEmpty()) {
                throw new IllegalStateException("Missing Geocodio configuration");
            }

            GeocodioDao dao = new GeocodioDao(apiKey, baseUrl);

            getServletContext().setAttribute("geocodioDao", dao);

            // Cognito properties
            Properties cognitoProperties = loadProperties("/cognito.properties");
            getServletContext().setAttribute("cognitoProperties", cognitoProperties);

            // Instruments for the search dropdown
            GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);
            getServletContext().setAttribute("instruments", instrumentDao.getAll());

            logger.info("Application startup complete");

        } catch (Exception e) {
            logger.error("Application startup failed", e);
            throw new ServletException("Application startup failed", e);
        }
    }
}
