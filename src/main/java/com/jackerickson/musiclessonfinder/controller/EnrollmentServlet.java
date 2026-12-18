package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Enrollment;
import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.Student;
import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Signs the logged-in student up for a lesson.
 */
@WebServlet("/enroll")
public class EnrollmentServlet extends BaseUserServlet {

    /**
     * Signs the logged-in student up for a lesson, then redirects to the student profile page.
     * Visitors who aren't logged in are sent to log in, teachers are shown an error,
     * and students can't sign up for the same lesson twice or for a full lesson.
     *
     * @param req the HTTP request, with the lessonId parameter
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

        if (user.getTeacher() != null) {
            showError(req, resp, HttpServletResponse.SC_FORBIDDEN,
                    "Teachers cannot sign up for lessons. Please create a separate student account.");
            return;
        }

        Student student = user.getStudent();

        // Logged in but hasn't finished registering
        if (student == null) {
            resp.sendRedirect(req.getContextPath() + "/chooseAccountType.jsp");
            return;
        }

        long lessonId;

        try {
            lessonId = Long.parseLong(req.getParameter("lessonId"));
        } catch (NumberFormatException e) {
            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid lesson.");
            return;
        }

        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);
        Lesson lesson = lessonDao.getById(lessonId);

        if (lesson == null || !lesson.isActive()) {
            showError(req, resp, HttpServletResponse.SC_NOT_FOUND,
                    "That lesson could not be found.");
            return;
        }

        GenericDao<Enrollment> enrollmentDao = new GenericDao<>(Enrollment.class);
        List<Enrollment> enrollments = enrollmentDao.getByPropertyEqual("student", student);

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getLesson().getId().equals(lesson.getId())) {
                showError(req, resp, HttpServletResponse.SC_CONFLICT,
                        "You are already signed up for this lesson.");
                return;
            }
        }

        List<Enrollment> lessonEnrollments = enrollmentDao.getByPropertyEqual("lesson", lesson);

        if (lessonEnrollments.size() >= lesson.getMaxStudents()) {
            showError(req, resp, HttpServletResponse.SC_CONFLICT,
                    "This lesson is full.");
            return;
        }

        enrollmentDao.insert(new Enrollment(student, lesson));
        logger.info("Student {} signed up for lesson {}", student.getId(), lesson.getId());

        resp.sendRedirect(req.getContextPath() + "/studentProfile");
    }
}