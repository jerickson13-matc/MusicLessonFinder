package com.jackerickson.musiclessonfinder.controller;

import com.geocodio.Location;
import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.persistence.GeocodioDao;
import com.jackerickson.musiclessonfinder.persistence.LessonSearchDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Comparator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Handles music lesson searches.
 */
@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private static final Logger logger = LogManager.getLogger(SearchServlet.class);
    /**
     * Searches for lessons and forwards the results to the JSP.
     *
     * @param request the HTTP request
     * @param response the HTTP response
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String instrumentIdString = request.getParameter("instrument");
        String zipCode = request.getParameter("zipCode");
        String radiusString = request.getParameter("radius");

        if (instrumentIdString == null || !instrumentIdString.matches("[0-9]+")
                || zipCode == null || !zipCode.matches("[0-9]{5}")
                || radiusString == null
                || !radiusString.matches("5|10|25|50")) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage",
                    "Please enter a valid instrument, ZIP code, and search radius.");

            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        long instrumentId = Long.parseLong(instrumentIdString);
        int radius = Integer.parseInt(radiusString);

        // Sort by distance unless price was chosen
        String sort = "price".equals(request.getParameter("sort")) ? "price" : "distance";

        GeocodioDao geocodioDao = (GeocodioDao)
                getServletContext().getAttribute("geocodioDao");

        if (geocodioDao == null) {
            logger.error("GeocodioDao is not initialized.");

            response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            request.setAttribute("errorMessage",
                    "Location search is temporarily unavailable. Please try again later.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        Location location;

        try {
            location = geocodioDao.getCoordinates(zipCode);
        } catch (Exception e) {
            logger.error("Unable to look up ZIP code.", e);

            response.setStatus(HttpServletResponse.SC_BAD_GATEWAY);
            request.setAttribute("errorMessage",
                    "We couldn't look up that ZIP code. Please try again.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        if (location == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("errorMessage",
                    "ZIP code not found. Please check your entry.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        LessonSearchDao searchDao = new LessonSearchDao();

        List<Lesson> lessons = searchDao.searchLessons(
                instrumentId,
                location.getLat(),
                location.getLng(),
                radius
        );

        // Results come back nearest first, so only re-sort for price
        if ("price".equals(sort)) {
            lessons.sort(Comparator.comparing(Lesson::getPrice));
        }

        request.setAttribute("lessons", lessons);
        request.setAttribute("instrumentId", instrumentId);
        request.setAttribute("zipCode", zipCode);
        request.setAttribute("radius", radius);
        request.setAttribute("sort", sort);

        request.getRequestDispatcher("/results.jsp")
                .forward(request, response);
    }
}