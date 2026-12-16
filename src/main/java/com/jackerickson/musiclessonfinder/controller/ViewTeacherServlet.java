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
 * Displays a teacher's public profile and active lessons.
 */
@WebServlet("/teacher")
public class ViewTeacherServlet extends BaseUserServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        long teacherId;

        try {
            teacherId = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Invalid teacher.");
            return;
        }

        GenericDao<Teacher> teacherDao = new GenericDao<>(Teacher.class);
        Teacher teacher = teacherDao.getById(teacherId);

        if (teacher == null) {
            showError(req, resp, HttpServletResponse.SC_NOT_FOUND,
                    "That teacher could not be found.");
            return;
        }

        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);
        List<Lesson> lessons = lessonDao.getByPropertyEqual("teacher", teacher);

        // Only show active lessons to visitors
        lessons.removeIf(lesson -> !lesson.isActive());

        req.setAttribute("teacher", teacher);
        req.setAttribute("lessons", lessons);
        req.getRequestDispatcher("/viewTeacher.jsp").forward(req, resp);
    }
}