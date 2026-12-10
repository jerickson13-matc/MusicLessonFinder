package com.jackerickson.musiclessonfinder.controller;

import com.geocodio.Location;
import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;
import com.jackerickson.musiclessonfinder.persistence.GeocodioDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;

/**
 * Saves new Teacher profiles to the database.
 */
@WebServlet("/registerTeacher")
public class teacherRegistrationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/logIn");
            return;
        }

        Long userId = ((Number) session.getAttribute("userId")).longValue();

        GenericDao<User> userDao = new GenericDao<>(User.class);
        User user = userDao.getById(userId);

        if (user == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            req.setAttribute("errorMessage", "Your account could not be found. Please log in again.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }

        // Prevent users from creating another profile.
        if (user.getStudent() != null || user.getTeacher() != null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }

        String displayName = req.getParameter("displayName");
        String aboutMe = req.getParameter("aboutMe");
        String yearsExperience = req.getParameter("yearsExperience");
        String zipCode = req.getParameter("zipCode");
        String city = req.getParameter("city");
        String state = req.getParameter("state");
        String profilePictureUrl = req.getParameter("profilePictureUrl");

        if (displayName == null || displayName.trim().isEmpty()
                || displayName.trim().length() > 100
                || zipCode == null || !zipCode.matches("[0-9]{5}")
                || city == null || city.trim().isEmpty()
                || city.trim().length() > 100
                || state == null || !state.trim().matches("[a-zA-Z]{2}")
                || (profilePictureUrl != null && profilePictureUrl.length() > 500)) {

            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errorMessage", "Invalid teacher registration information. Please check your entries.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }

        Teacher teacher = new Teacher();
        teacher.setUser(user);
        teacher.setDisplayName(displayName.trim());
        teacher.setAboutMe(aboutMe);
        teacher.setZipCode(zipCode);
        teacher.setCity(city.trim());
        teacher.setState(state.trim().toUpperCase());
        teacher.setProfilePictureUrl(profilePictureUrl);

        // Years of experience is optional.
        if (yearsExperience != null && !yearsExperience.trim().isEmpty()) {
            try {
                int years = Integer.parseInt(yearsExperience);

                if (years < 0) {
                    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    req.setAttribute("errorMessage", "Years of experience cannot be negative.");
                    req.getRequestDispatcher("/error.jsp").forward(req, resp);
                    return;
                }

                teacher.setYearsExperience(years);

            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                req.setAttribute("errorMessage", "Please enter a valid number of years of experience.");
                req.getRequestDispatcher("/error.jsp").forward(req, resp);
                return;
            }
        }

        // Get the existing GeocodioDao from the application context.
        GeocodioDao geocodioDao = (GeocodioDao)
                getServletContext().getAttribute("geocodioDao");

        if (geocodioDao == null) {
            resp.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            req.setAttribute("errorMessage", "Location lookup is temporarily unavailable.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }

        // Look up the ZIP code submitted in the registration form.
        Location location;

        try {
            location = geocodioDao.getCoordinates(zipCode);
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_BAD_GATEWAY);
            req.setAttribute("errorMessage", "Unable to look up ZIP code. Please try again.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }

        if (location == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("errorMessage", "ZIP code not found. Please check your ZIP code.");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }

        // Save the coordinates to the Teacher object.
        teacher.setLatitude(BigDecimal.valueOf(location.getLat()));
        teacher.setLongitude(BigDecimal.valueOf(location.getLng()));

        // Save the Teacher profile to the database.
        GenericDao<Teacher> teacherDao = new GenericDao<>(Teacher.class);
        teacherDao.insert(teacher);

        resp.sendRedirect(req.getContextPath() + "/teacherProfile.jsp");
    }
}
