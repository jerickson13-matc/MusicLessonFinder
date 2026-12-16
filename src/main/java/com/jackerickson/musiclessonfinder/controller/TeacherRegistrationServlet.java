package com.jackerickson.musiclessonfinder.controller;

import com.geocodio.Location;
import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;
import com.jackerickson.musiclessonfinder.persistence.GeocodioDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

/**
 * Creates and updates Teacher profiles.
 */
@WebServlet("/registerTeacher")
public class TeacherRegistrationServlet extends BaseUserServlet {

    /**
     * Shows the teacher form, filled in with the teacher's info if they already have a profile.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return;
        }

        // Students can't use the teacher form
        if (user.getStudent() != null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }

        req.setAttribute("teacher", user.getTeacher());
        req.getRequestDispatcher("/teacherRegistration.jsp").forward(req, resp);
    }

    /**
     * Creates a new teacher profile, or updates the existing one, then redirects
     * to the teacher profile page. The ZIP code is looked up with Geocodio to
     * save the teacher's location for lesson searches.
     *
     * @param req the HTTP request, with the teacher form fields
     * @param resp the HTTP response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return;
        }

        // Students can't use the teacher form
        if (user.getStudent() != null) {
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

            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Invalid teacher information. Please check your entries.");
            return;
        }

        Teacher teacher = user.getTeacher();
        boolean isNewTeacher = teacher == null;

        if (isNewTeacher) {
            teacher = new Teacher();
            teacher.setUser(user);
        }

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
                    showError(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Years of experience cannot be negative.");
                    return;
                }

                teacher.setYearsExperience(years);

            } catch (NumberFormatException e) {
                showError(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Please enter a valid number of years of experience.");
                return;
            }
        } else {
            teacher.setYearsExperience(null);
        }

        // Get the existing GeocodioDao from the application context.
        GeocodioDao geocodioDao = (GeocodioDao)
                getServletContext().getAttribute("geocodioDao");

        if (geocodioDao == null) {
            showError(req, resp, HttpServletResponse.SC_SERVICE_UNAVAILABLE, "Location lookup is temporarily unavailable.");
            return;
        }

        // Look up the ZIP code submitted in the registration form.
        Location location;

        try {
            location = geocodioDao.getCoordinates(zipCode);
        } catch (Exception e) {
            logger.error("Unable to look up ZIP code " + zipCode, e);
            showError(req, resp, HttpServletResponse.SC_BAD_GATEWAY, "Unable to look up ZIP code. Please try again.");
            return;
        }

        if (location == null) {
            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST, "ZIP code not found. Please check your ZIP code.");
            return;
        }

        // Save the coordinates to the Teacher object.
        teacher.setLatitude(BigDecimal.valueOf(location.getLat()));
        teacher.setLongitude(BigDecimal.valueOf(location.getLng()));

        // Save the Teacher profile to the database.
        GenericDao<Teacher> teacherDao = new GenericDao<>(Teacher.class);

        if (isNewTeacher) {
            teacherDao.insert(teacher);
            logger.info("User {} registered as a teacher", user.getId());
            req.getSession().setAttribute("accountType", "teacher");
        } else {
            teacherDao.update(teacher);
            logger.info("Teacher {} updated their profile", teacher.getId());
        }

        resp.sendRedirect(req.getContextPath() + "/teacherProfile");
    }
}
