package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Displays the logged-in teacher's profile and lessons.
 */
@WebServlet("/teacherProfile")
public class TeacherProfileServlet extends BaseUserServlet {

    /**
     * Loads the logged-in teacher's profile and lessons,
     * then forwards to the teacher profile page.
     *
     * @param req the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Teacher teacher = getLoggedInTeacher(req, resp);

        if (teacher == null) {
            return;
        }

        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);
        List<Lesson> lessons = lessonDao.getByPropertyEqual("teacher", teacher);

        req.setAttribute("teacher", teacher);
        req.setAttribute("lessons", lessons);
        req.getRequestDispatcher("/teacherProfile.jsp").forward(req, resp);
    }
}