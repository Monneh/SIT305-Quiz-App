package com.example.sit305quizapp;

public class Question {
    private final String title;
    private final String detail;
    private final String[] answers;
    private final int correctIndex;

    public Question(String title, String detail, String[] answers, int correctIndex) {
        this.title = title;
        this.detail = detail;
        this.answers = answers;
        this.correctIndex = correctIndex;
    }

    public String getTitle() {
        return title;
    }

    public String getDetail() {
        return detail;
    }

    public String[] getAnswers() {
        return answers;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }
}
