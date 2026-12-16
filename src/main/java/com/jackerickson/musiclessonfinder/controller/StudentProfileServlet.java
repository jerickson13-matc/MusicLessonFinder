package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Enrollment;
import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Displays the logged-in student's profile and enrolled lessons.
 */
@WebServlet("/studentProfile")
public class StudentProfileServlet extends BaseUserServlet {

    /**
     * Loads the logged-in student's profile and enrolled lessons,
     * then forwards to the student profile page.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Student student = getLoggedInStudent(req, resp);

        if (student == null) {
            return;
        }

        GenericDao<Enrollment> enrollmentDao = new GenericDao<>(Enrollment.class);
        List<Enrollment> enrollments = enrollmentDao.getByPropertyEqual("student", student);

        req.setAttribute("student", student);
        req.setAttribute("enrollments", enrollments);
        req.getRequestDispatcher("/studentProfile.jsp").forward(req, resp);
    }
}