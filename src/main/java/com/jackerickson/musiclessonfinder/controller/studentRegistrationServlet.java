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
 * Saves new Student profiles to the database.
 */
@WebServlet("/registerStudent")
public class StudentRegistrationServlet extends BaseRegistrationServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getUserToRegister(req, resp);

        if (user == null) {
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
                    "Invalid student registration information. Please check your entries.");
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

        req.getSession().setAttribute("accountType", "student");

        resp.sendRedirect(req.getContextPath() + "/studentProfile.jsp");
    }
}
