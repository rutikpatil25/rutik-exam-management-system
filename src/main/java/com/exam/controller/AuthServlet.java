package com.exam.controller;

import com.exam.dao.UserDAO;
import com.exam.model.User;
import com.exam.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet({"/login", "/register", "/logout"})
public class AuthServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String path = req.getServletPath();
        if ("/logout".equals(path)) {
            HttpSession s = req.getSession(false);
            if (s != null) s.invalidate();
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User u = currentUser(req);
        if (u != null) { redirectHome(req, res, u); return; }
        req.getRequestDispatcher("/register".equals(path) ? "/WEB-INF/views/register.jsp" : "/WEB-INF/views/login.jsp")
           .forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            if ("/register".equals(req.getServletPath())) register(req, res); else login(req, res);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    private void login(HttpServletRequest req, HttpServletResponse res) throws SQLException, ServletException, IOException {
        String email = trim(req.getParameter("email")).toLowerCase();
        String password = trim(req.getParameter("password"));
        User user = (email.isEmpty() || password.isEmpty()) ? null : userDAO.login(email, PasswordUtil.hash(password));
        if (user == null) {
            req.setAttribute("error", "Invalid email or password.");
            req.setAttribute("email", email);
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, res);
            return;
        }
        HttpSession session = req.getSession(true);
        req.changeSessionId();                       // prevent session fixation
        session.setAttribute("user", user);
        session.setMaxInactiveInterval(30 * 60);
        redirectHome(req, res, user);
    }

    private void register(HttpServletRequest req, HttpServletResponse res) throws SQLException, ServletException, IOException {
        String name = trim(req.getParameter("name"));
        String email = trim(req.getParameter("email")).toLowerCase();
        String password = trim(req.getParameter("password"));
        String confirm = trim(req.getParameter("confirm"));

        String error = null;
        if (name.length() < 2) error = "Please enter your name.";
        else if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) error = "Enter a valid email address.";
        else if (password.length() < 6) error = "Password must be at least 6 characters.";
        else if (!password.equals(confirm)) error = "Passwords do not match.";
        else if (userDAO.emailExists(email)) error = "An account with this email already exists.";

        if (error != null) {
            req.setAttribute("error", error);
            req.setAttribute("name", name);
            req.setAttribute("email", email);
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, res);
            return;
        }
        userDAO.registerStudent(name, email, PasswordUtil.hash(password));
        req.getSession(true).setAttribute("flash", "Registration successful. Please log in.");
        res.sendRedirect(req.getContextPath() + "/login");
    }

    private User currentUser(HttpServletRequest req) {
        HttpSession s = req.getSession(false);
        return s == null ? null : (User) s.getAttribute("user");
    }

    private void redirectHome(HttpServletRequest req, HttpServletResponse res, User u) throws IOException {
        res.sendRedirect(req.getContextPath() + (u.isAdmin() ? "/admin/questions" : "/student/dashboard"));
    }

    private String trim(String s) { return s == null ? "" : s.trim(); }
}
