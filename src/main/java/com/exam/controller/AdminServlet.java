package com.exam.controller;

import com.exam.dao.QuestionDAO;
import com.exam.model.Question;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/** Admin: list / add / update / delete questions. */
@WebServlet("/admin/questions")
public class AdminServlet extends HttpServlet {
    private final QuestionDAO dao = new QuestionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                req.getRequestDispatcher("/WEB-INF/views/admin/questionForm.jsp").forward(req, res);
            } else if ("edit".equals(action)) {
                Question q = dao.findById(parseId(req.getParameter("id")));
                if (q == null) { flash(req, "Question not found."); res.sendRedirect(req.getContextPath() + "/admin/questions"); return; }
                req.setAttribute("question", q);
                req.getRequestDispatcher("/WEB-INF/views/admin/questionForm.jsp").forward(req, res);
            } else {
                req.setAttribute("questions", dao.findAll());
                req.getRequestDispatcher("/WEB-INF/views/admin/questions.jsp").forward(req, res);
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("delete".equals(action)) {
                dao.delete(parseId(req.getParameter("id")));
                flash(req, "Question deleted.");
            } else if ("save".equals(action)) {
                Question q = new Question();
                q.setId(parseId(req.getParameter("id")));
                q.setQuestionText(t(req.getParameter("questionText")));
                q.setOptionA(t(req.getParameter("optionA")));
                q.setOptionB(t(req.getParameter("optionB")));
                q.setOptionC(t(req.getParameter("optionC")));
                q.setOptionD(t(req.getParameter("optionD")));
                q.setCorrectOption(t(req.getParameter("correctOption")).toUpperCase());

                if (q.getQuestionText().isEmpty() || q.getOptionA().isEmpty() || q.getOptionB().isEmpty()
                        || q.getOptionC().isEmpty() || q.getOptionD().isEmpty()
                        || !q.getCorrectOption().matches("[ABCD]")) {
                    req.setAttribute("error", "All fields are required and a correct option must be selected.");
                    req.setAttribute("question", q);
                    req.getRequestDispatcher("/WEB-INF/views/admin/questionForm.jsp").forward(req, res);
                    return;
                }
                if (q.getId() > 0) { dao.update(q); flash(req, "Question updated."); }
                else { dao.add(q); flash(req, "Question added."); }
            }
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
        res.sendRedirect(req.getContextPath() + "/admin/questions");
    }

    private int parseId(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }
    private String t(String s) { return s == null ? "" : s.trim(); }
    private void flash(HttpServletRequest req, String msg) { req.getSession().setAttribute("flash", msg); }
}
