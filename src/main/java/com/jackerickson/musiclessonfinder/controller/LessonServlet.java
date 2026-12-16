package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.Instrument;
import com.jackerickson.musiclessonfinder.entity.Lesson;
import com.jackerickson.musiclessonfinder.entity.Teacher;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

/**
 * Creates, updates and deletes the logged-in teacher's lessons.
 */
@WebServlet("/lessonForm")
public class LessonServlet extends BaseUserServlet {

    /**
     * Shows the lesson form, filled in when editing an existing lesson.
     *
     * @param req the HTTP request, with an optional lessonId parameter for editing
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

        // Editing an existing lesson
        if (req.getParameter("lessonId") != null) {
            Lesson lesson = getTeachersLesson(req, resp, teacher);

            if (lesson == null) {
                return;
            }

            req.setAttribute("lesson", lesson);
        }

        req.getRequestDispatcher("/lessonForm.jsp").forward(req, resp);
    }

    /**
     * Creates a new lesson, updates an existing one, or deletes one,
     * then redirects to the teacher profile page.
     *
     * @param req the HTTP request, with the lesson form fields, or the
     *            lessonId and delete parameters when deleting
     * @param resp the HTTP response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Teacher teacher = getLoggedInTeacher(req, resp);

        if (teacher == null) {
            return;
        }

        // Deleting a lesson
        if (req.getParameter("delete") != null) {
            Lesson lesson = getTeachersLesson(req, resp, teacher);

            if (lesson == null) {
                return;
            }

            GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);
            lessonDao.delete(lesson);
            logger.info("Teacher {} deleted lesson {}", teacher.getId(), lesson.getId());

            resp.sendRedirect(req.getContextPath() + "/teacherProfile");
            return;
        }

        Lesson lesson;
        String lessonIdParam = req.getParameter("lessonId");

        if (lessonIdParam == null || lessonIdParam.isEmpty()) {
            lesson = new Lesson();
            lesson.setTeacher(teacher);
        } else {
            lesson = getTeachersLesson(req, resp, teacher);

            if (lesson == null) {
                return;
            }
        }

        String title = req.getParameter("title");
        String description = req.getParameter("description");

        Instrument instrument;
        BigDecimal price;
        LocalDateTime startDatetime;
        int durationMinutes;
        int maxStudents;

        // Badly formatted values
        try {
            GenericDao<Instrument> instrumentDao = new GenericDao<>(Instrument.class);
            instrument = instrumentDao.getById(Long.parseLong(req.getParameter("instrumentId")));
            price = new BigDecimal(req.getParameter("price"));
            startDatetime = LocalDateTime.parse(req.getParameter("startDatetime"));
            durationMinutes = Integer.parseInt(req.getParameter("durationMinutes"));
            maxStudents = Integer.parseInt(req.getParameter("maxStudents"));
        } catch (NumberFormatException | DateTimeParseException e) {
            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid lesson information. Please check your entries.");
            return;
        }

        if (title == null || title.trim().isEmpty() || title.trim().length() > 150
                || instrument == null
                || price.compareTo(BigDecimal.ZERO) < 0
                || durationMinutes < 1
                || maxStudents < 1) {

            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid lesson information. Please check your entries.");
            return;
        }

        lesson.setTitle(title.trim());
        lesson.setDescription(description);
        lesson.setInstrument(instrument);
        lesson.setPrice(price);
        lesson.setStartDatetime(startDatetime);
        lesson.setDurationMinutes(durationMinutes);
        lesson.setMaxStudents(maxStudents);
        lesson.setActive(req.getParameter("active") != null);

        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);

        if (lesson.getId() == null) {
            lessonDao.insert(lesson);
            logger.info("Teacher {} created lesson {}", teacher.getId(), lesson.getId());
        } else {
            lessonDao.update(lesson);
            logger.info("Teacher {} updated lesson {}", teacher.getId(), lesson.getId());
        }

        resp.sendRedirect(req.getContextPath() + "/teacherProfile");
    }

    /**
     * Gets the lesson from the lessonId parameter, if it belongs to the teacher.
     * Otherwise shows an error and returns null.
     *
     * @param req servlet request
     * @param resp servlet response
     * @param teacher the logged-in teacher
     * @return the lesson, or null if the request was already handled
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    private Lesson getTeachersLesson(HttpServletRequest req, HttpServletResponse resp,
                                     Teacher teacher)
            throws ServletException, IOException {

        long lessonId;

        try {
            lessonId = Long.parseLong(req.getParameter("lessonId"));
        } catch (NumberFormatException e) {
            showError(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Invalid lesson.");
            return null;
        }

        GenericDao<Lesson> lessonDao = new GenericDao<>(Lesson.class);
        Lesson lesson = lessonDao.getById(lessonId);

        // Teachers can only edit their own lessons
        if (lesson == null || !lesson.getTeacher().getId().equals(teacher.getId())) {
            showError(req, resp, HttpServletResponse.SC_NOT_FOUND,
                    "That lesson could not be found.");
            return null;
        }

        return lesson;
    }
}