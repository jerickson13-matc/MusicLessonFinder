package com.jackerickson.musiclessonfinder.controller;

import com.jackerickson.musiclessonfinder.entity.User;
import com.jackerickson.musiclessonfinder.persistence.GenericDao;
import com.jackerickson.musiclessonfinder.entity.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Shared code for servlets that need the logged-in user.
 */
public abstract class BaseUserServlet extends HttpServlet {

    /**
     * Gets the logged-in user.
     * If no one is logged in, sends them to log in and returns null.
     *
     * @param req servlet request
     * @param resp servlet response
     * @return the logged-in user, or null if the request was already handled
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    protected User getLoggedInUser(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/logIn");
            return null;
        }

        long userId = ((Number) session.getAttribute("userId")).longValue();

        GenericDao<User> userDao = new GenericDao<>(User.class);
        User user = userDao.getById(userId);

        if (user == null) {
            showError(req, resp, HttpServletResponse.SC_UNAUTHORIZED,
                    "Your account could not be found. Please log in again.");
            return null;
        }

        return user;
    }

    /**
     * Gets the logged-in user who does not have a profile yet.
     * If there is no such user, sends them to the right page and returns null.
     *
     * @param req servlet request
     * @param resp servlet response
     * @return the user to register, or null if the request was already handled
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    protected User getUserToRegister(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return null;
        }

        // Prevent users from creating another profile
        if (user.getStudent() != null || user.getTeacher() != null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return null;
        }

        return user;
    }

    /**
     * Gets the logged-in user's student profile.
     * If the user is not a student, sends them to the home page and returns null.
     *
     * @param req servlet request
     * @param resp servlet response
     * @return the student, or null if the request was already handled
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    protected Student getLoggedInStudent(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getLoggedInUser(req, resp);

        if (user == null) {
            return null;
        }

        if (user.getStudent() == null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return null;
        }

        return user.getStudent();
    }

    /**
     * Shows the error page with a message.
     *
     * @param req servlet request
     * @param resp servlet response
     * @param status the HTTP status code
     * @param message the message to display
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    protected void showError(HttpServletRequest req, HttpServletResponse resp,
                             int status, String message)
            throws ServletException, IOException {

        resp.setStatus(status);
        req.setAttribute("errorMessage", message);
        req.getRequestDispatcher("/error.jsp").forward(req, resp);
    }

}
