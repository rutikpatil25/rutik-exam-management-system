package com.exam.model;

public class AnswerReview {
    private final Question question;
    private final String selected;

    public AnswerReview(Question question, String selected) {
        this.question = question; this.selected = selected;
    }
    public Question getQuestion() { return question; }
    public String getSelected() { return selected; }
    public String getSelectedText() { return question.optionText(selected); }
    public String getCorrectText() { return question.optionText(question.getCorrectOption()); }
    public boolean isCorrect() { return selected != null && selected.equals(question.getCorrectOption()); }
}
