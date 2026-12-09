package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Saves new Student profiles to the database.
 */
@WebServlet("/registerStudent")
public class studentRegistrationServlet  extends HttpServlet {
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
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // Prevent users from creating another profile
        if (user.getStudent() != null || user.getTeacher() != null) {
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

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid student registration information.");
            return;
        }

        Student student = new Student();
        student.setUser(user);
        student.setDisplayName(displayName.trim());
        student.setContactEmail(contactEmail);
        student.setPhoneNumber(phoneNumber);
        student.setProfilePictureUrl(profilePictureUrl);

        GenericDao<Student> studentDao = new GenericDao<>(Student.class);
        studentDao.insert(student);

        resp.sendRedirect(req.getContextPath() + "/studentProfile.jsp");
    }

}
