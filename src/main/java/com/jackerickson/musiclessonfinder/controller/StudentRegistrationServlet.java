package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Creates and updates Student profiles.
 */
@WebServlet("/registerStudent")
public class StudentRegistrationServlet extends BaseUserServlet {

    /**
     * Shows the student form, filled in with the student's info if they already have a profile.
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

        // Teachers can't use the student form
        if (user.getTeacher() != null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }

        req.setAttribute("student", user.getStudent());
        req.getRequestDispatcher("/studentRegistration.jsp").forward(req, resp);
    }

    /**
     * Creates a new student profile, or updates the existing one,
     * then redirects to the student profile page.
     *
     * @param req the HTTP request, with the student form fields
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

        // Teachers can't use the student form
        if (user.getTeacher() != null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }

        String displayName = req.getParameter("displayName");
        String contactEmail = req.getParameter("contactEmail");
        String phoneNumber = req.getParameter("phoneNumber");
        String profilePictureUrl = req.getParameter("profilePictureUrl");

        if (displayName == null || displayName.trim().isEmpty()
                || displayName.trim().length() > 100
                || (contactEmail != null && contactEmail.length() > 255)
                || (phoneNumber != null && phoneNumber.length() > 20)
                || (profilePictureUrl != null && profilePictureUrl.length() > 500)) {

            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid student information. Please check your entries.");
            return;
        }

        Student student = user.getStudent();
        boolean isNewStudent = student == null;

        if (isNewStudent) {
            student = new Student();
            student.setUser(user);
        }
        student.setDisplayName(displayName.trim());
        student.setContactEmail(contactEmail);
        student.setPhoneNumber(phoneNumber);
        student.setProfilePictureUrl(profilePictureUrl);

        GenericDao<Student> studentDao = new GenericDao<>(Student.class);

        if (isNewStudent) {
            studentDao.insert(student);
            logger.info("User {} registered as a student", user.getId());
            req.getSession().setAttribute("accountType", "student");
        } else {
            studentDao.update(student);
            logger.info("Student {} updated their profile", student.getId());
        }

        resp.sendRedirect(req.getContextPath() + "/studentProfile");
    }
}
