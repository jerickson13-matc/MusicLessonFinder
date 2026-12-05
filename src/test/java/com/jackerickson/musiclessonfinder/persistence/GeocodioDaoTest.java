package com.jackerickson.musiclessonfinder.persistence;

import com.geocodio.Location;
import org.junit.jupiter.api.Test;
import com.jackerickson.musiclessonfinder.util.PropertiesLoader;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the GeocodioDao REST API integration.
 */
public class GeocodioDaoTest implements PropertiesLoader{

    /**
     * Verifies that the Geocodio API returns the expected
     * latitude and longitude for a known ZIP code.
     */
    @Test
    public void testGeocodioJSON() throws Exception {
        Properties properties = loadProperties("/geocodio.properties");
        String apiKey = properties.getProperty("geocodio.api.key");
        String baseUrl = properties.getProperty("geocodio.api.url");

        String zipCodeTest = "53703";
        double expectedLat = 43.079575;
        double expectedLng = -89.378389;

        GeocodioDao dao = new GeocodioDao(apiKey, baseUrl);

        Location location = dao.getCoordinates(zipCodeTest);

        assertNotNull(location);
        assertEquals(expectedLat, location.getLat());
        assertEquals(expectedLng, location.getLng());
    }
}
