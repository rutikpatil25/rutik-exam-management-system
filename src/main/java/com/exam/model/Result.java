package com.exam.model;

import java.util.Date;

public class Result {
    private int id, userId, score, total;
    private Date takenAt;

    public Result(int id, int userId, int score, int total, Date takenAt) {
        this.id = id; this.userId = userId; this.score = score; this.total = total; this.takenAt = takenAt;
    }
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getScore() { return score; }
    public int getTotal() { return total; }
    public Date getTakenAt() { return takenAt; }
    public int getPercent() { return total == 0 ? 0 : Math.round(score * 100f / total); }
    public boolean isPassed() { return getPercent() >= 40; }
}
