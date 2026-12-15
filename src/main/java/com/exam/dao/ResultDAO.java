package com.exam.dao;

import com.exam.model.AnswerReview;
import com.exam.model.Question;
import com.exam.model.Result;
import com.exam.util.DBConnection;
import java.sql.*;
import java.util.*;

public class ResultDAO {

    /** Saves the result and all answers in a single transaction. Returns the new result id. */
    public int save(int userId, int score, int total, Map<Integer, String> answers) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                int resultId;
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO results(user_id,score,total) VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, userId);
                    ps.setInt(2, score);
                    ps.setInt(3, total);
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) { rs.next(); resultId = rs.getInt(1); }
                }
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO result_answers(result_id,question_id,selected_option) VALUES(?,?,?)")) {
                    for (Map.Entry<Integer, String> e : answers.entrySet()) {
                        ps.setInt(1, resultId);
                        ps.setInt(2, e.getKey());
                        if (e.getValue() == null) ps.setNull(3, Types.CHAR); else ps.setString(3, e.getValue());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
                c.commit();
                return resultId;
            } catch (SQLException ex) {
                c.rollback();
                throw ex;
            }
        }
    }

    public List<Result> findByUser(int userId) throws SQLException {
        List<Result> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT id,user_id,score,total,taken_at FROM results WHERE user_id=? ORDER BY taken_at DESC, id DESC")) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new Result(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getInt(4), rs.getTimestamp(5)));
            }
        }
        return list;
    }

    public Result findById(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id,user_id,score,total,taken_at FROM results WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new Result(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getInt(4), rs.getTimestamp(5)) : null;
            }
        }
    }

    public List<AnswerReview> findReview(int resultId) throws SQLException {
        String sql = "SELECT q.id,q.question_text,q.option_a,q.option_b,q.option_c,q.option_d,q.correct_option,ra.selected_option "
                + "FROM result_answers ra JOIN questions q ON q.id=ra.question_id WHERE ra.result_id=? ORDER BY q.id";
        List<AnswerReview> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, resultId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Question q = new Question(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
                            rs.getString(5), rs.getString(6), rs.getString(7));
                    list.add(new AnswerReview(q, rs.getString(8)));
                }
            }
        }
        return list;
    }
}
