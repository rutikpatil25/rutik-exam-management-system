package com.exam.controller;

import com.exam.dao.QuestionDAO;
import com.exam.dao.ResultDAO;
import com.exam.model.Question;
import com.exam.model.Result;
import com.exam.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

/** Student: dashboard, take exam, submit (auto-grade), view result. */
@WebServlet({"/student/dashboard", "/student/exam", "/student/submit", "/student/result"})
public class ExamServlet extends HttpServlet {
    private static final int SECONDS_PER_QUESTION = 60;
    private final QuestionDAO questionDAO = new QuestionDAO();
    private final ResultDAO resultDAO = new ResultDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        String ctx = req.getContextPath();
        try {
            switch (req.getServletPath()) {
                case "/student/exam": {
                    List<Question> questions = questionDAO.findAll();
                    if (questions.isEmpty()) {
                        req.getSession().setAttribute("flash", "No questions available yet. Please check back later.");
                        res.sendRedirect(ctx + "/student/dashboard");
                        return;
                    }
                    req.setAttribute("questions", questions);
                    req.setAttribute("seconds", questions.size() * SECONDS_PER_QUESTION);
                    req.getRequestDispatcher("/WEB-INF/views/student/exam.jsp").forward(req, res);
                    break;
                }
                case "/student/result": {
                    int id = parseId(req.getParameter("id"));
                    Result result = resultDAO.findById(id);
                    if (result == null || result.getUserId() != user.getId()) {   // students see only their own
                        res.sendRedirect(ctx + "/student/dashboard");
                        return;
                    }
                    req.setAttribute("result", result);
                    req.setAttribute("review", resultDAO.findReview(id));
                    req.getRequestDispatcher("/WEB-INF/views/student/result.jsp").forward(req, res);
                    break;
                }
                case "/student/submit":
                    res.sendRedirect(ctx + "/student/dashboard");
                    break;
                default: {
                    req.setAttribute("questionCount", questionDAO.count());
                    req.setAttribute("history", resultDAO.findByUser(user.getId()));
                    req.getRequestDispatcher("/WEB-INF/views/student/dashboard.jsp").forward(req, res);
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (!"/student/submit".equals(req.getServletPath())) { res.sendError(405); return; }
        User user = (User) req.getSession().getAttribute("user");
        try {
            List<Question> questions = questionDAO.findAll();
            Map<Integer, String> answers = new LinkedHashMap<>();
            int score = 0;
            for (Question q : questions) {
                String sel = req.getParameter("q_" + q.getId());
                if (sel == null || !sel.matches("[ABCD]")) sel = null;
                answers.put(q.getId(), sel);
                if (sel != null && sel.equals(q.getCorrectOption())) score++;   // automatic marking
            }
            int resultId = resultDAO.save(user.getId(), score, questions.size(), answers);
            res.sendRedirect(req.getContextPath() + "/student/result?id=" + resultId);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    private int parseId(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }
}
