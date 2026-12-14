package com.jackerickson.musiclessonfinder.persistence;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.geocodio.GeocodioResponse;
import com.geocodio.Location;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.ws.rs.client.*;
import javax.ws.rs.core.MediaType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
/**
 * Provides access to the Geocodio REST API to retrieve geographic coordinates from ZIP codes.
 */
public class GeocodioDao {

    private static final Logger logger = LogManager.getLogger(GeocodioDao.class);
    private final String apiKey;
    private final String baseUrl;
    private final Client client;
    private final ObjectMapper mapper;

    /**
     * Creates a GeocodioDao.
     *
     * @param apiKey the Geocodio API key
     * @param baseUrl the Geocodio API endpoint
     */
    public GeocodioDao(String apiKey, String baseUrl) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
        this.client = ClientBuilder.newClient();
        this.mapper = new ObjectMapper();
    }

    /**
     * Retrieves latitude and longitude for a ZIP code.
     *
     * @param zipCode the ZIP code to look up
     * @return the location containing latitude and longitude
     */
    public Location getCoordinates(String zipCode) {

        WebTarget target = client.target(baseUrl)
                .queryParam("q", zipCode)
                .queryParam("api_key", apiKey);

        String response = target.request(MediaType.APPLICATION_JSON_TYPE).get(String.class);

        GeocodioResponse geocodioResponse = null;

        try {
            geocodioResponse = mapper.readValue(response, GeocodioResponse.class);
        } catch (JsonProcessingException e) {
            logger.error("Error parsing Geocodio JSON response", e);
            throw new RuntimeException(e);
        }
        if (geocodioResponse == null
                || geocodioResponse.getResults() == null
                || geocodioResponse.getResults().isEmpty()) {
            return null;
        }
        return geocodioResponse.getResults().get(0).getLocation();
    }
}
