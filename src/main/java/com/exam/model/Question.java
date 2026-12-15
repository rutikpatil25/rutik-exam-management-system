package com.exam.model;

public class Question {
    private int id;
    private String questionText, optionA, optionB, optionC, optionD, correctOption;

    public Question() {}
    public Question(int id, String q, String a, String b, String c, String d, String correct) {
        this.id = id; this.questionText = q; this.optionA = a; this.optionB = b;
        this.optionC = c; this.optionD = d; this.correctOption = correct;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String v) { this.questionText = v; }
    public String getOptionA() { return optionA; }
    public void setOptionA(String v) { this.optionA = v; }
    public String getOptionB() { return optionB; }
    public void setOptionB(String v) { this.optionB = v; }
    public String getOptionC() { return optionC; }
    public void setOptionC(String v) { this.optionC = v; }
    public String getOptionD() { return optionD; }
    public void setOptionD(String v) { this.optionD = v; }
    public String getCorrectOption() { return correctOption; }
    public void setCorrectOption(String v) { this.correctOption = v; }

    public String optionText(String letter) {
        if (letter == null) return null;
        switch (letter) {
            case "A": return optionA;
            case "B": return optionB;
            case "C": return optionC;
            case "D": return optionD;
            default: return null;
        }
    }
}
