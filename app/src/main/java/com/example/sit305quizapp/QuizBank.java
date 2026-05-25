package com.example.sit305quizapp;

public final class QuizBank {
    private QuizBank() {
    }

    public static Question[] getQuestions() {
        return new Question[]{
                new Question(
                        "Maths question title:",
                        "What is 1 + 1?",
                        new String[]{"1", "2", "3", "4"},
                        1
                ),
                new Question(
                        "Maths question title:",
                        "What is 3 x 3?",
                        new String[]{"6", "8", "9", "12"},
                        2
                ),
                new Question(
                        "Maths question title:",
                        "What is 10 - 4?",
                        new String[]{"4", "5", "6", "7"},
                        2
                ),
                new Question(
                        "Maths question title:",
                        "What is 5 + 7?",
                        new String[]{"10", "11", "12", "13"},
                        2
                ),
                new Question(
                        "Maths question title:",
                        "What is 20 / 5?",
                        new String[]{"2", "3", "4", "5"},
                        2
                )
        };
    }
}
