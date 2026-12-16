package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Enrollment;
import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Withdraws the logged-in student from a lesson.
 */
@WebServlet("/withdraw")
public class WithdrawServlet extends BaseUserServlet {

    /**
     * Removes the logged-in student's enrollment in a lesson,
     * then redirects to the student profile page.
     * Students can only withdraw from their own enrollments.
     *
     * @param req the HTTP request, with the enrollmentId parameter
     * @param resp the HTTP response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Student student = getLoggedInStudent(req, resp);

        if (student == null) {
            return;
        }

        long enrollmentId;

        try {
            enrollmentId = Long.parseLong(req.getParameter("enrollmentId"));
        } catch (NumberFormatException e) {
            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid enrollment.");
            return;
        }

        GenericDao<Enrollment> enrollmentDao = new GenericDao<>(Enrollment.class);
        Enrollment enrollment = enrollmentDao.getById(enrollmentId);

        // Students can only withdraw from their own enrollments
        if (enrollment == null || !enrollment.getStudent().getId().equals(student.getId())) {
            showError(req, resp, HttpServletResponse.SC_NOT_FOUND,
                    "That enrollment could not be found.");
            return;
        }

        enrollmentDao.delete(enrollment);
        logger.info("Student {} withdrew from lesson {}", student.getId(), enrollment.getLesson().getId());

        resp.sendRedirect(req.getContextPath() + "/studentProfile");
    }
}