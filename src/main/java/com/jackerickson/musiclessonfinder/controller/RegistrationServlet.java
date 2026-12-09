package com.jackerickson.musiclessonfinder.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Directs logged-in users to the appropriate registration form.
 */
@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    /**
     * Displays the Student or Teacher registration form.
     *
     * @param req servlet request
     * @param resp servlet response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Make sure the user is logged in
        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/logIn");
            return;
        }

        // Get the account type selected by the user
        String type = req.getParameter("type");

        // Display the appropriate registration form.
        if ("student".equals(type)) {
            req.getRequestDispatcher("/studentRegistration.jsp").forward(req, resp);

        } else if ("teacher".equals(type)) {
            req.getRequestDispatcher("/teacherRegistration.jsp").forward(req, resp);

        } else {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
