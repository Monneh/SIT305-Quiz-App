package com.example.sit305quizapp;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

public class QuizActivity extends Activity {
    public static final String EXTRA_SCORE = "score";
    public static final String EXTRA_TOTAL = "total";

    private final Question[] questions = QuizBank.getQuestions();
    private Button[] answerButtons;
    private TextView welcomeText;
    private TextView questionTitleText;
    private TextView questionDetailText;
    private TextView progressText;
    private ProgressBar progressBar;
    private Button submitButton;
    private Button nextButton;

    private int currentQuestionIndex = 0;
    private int selectedAnswerIndex = -1;
    private int score = 0;
    private boolean submitted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        welcomeText = findViewById(R.id.welcomeText);
        TextView backButton = findViewById(R.id.backButton);
        questionTitleText = findViewById(R.id.questionTitleText);
        questionDetailText = findViewById(R.id.questionDetailText);
        progressText = findViewById(R.id.progressText);
        progressBar = findViewById(R.id.progressBar);
        submitButton = findViewById(R.id.submitButton);
        nextButton = findViewById(R.id.nextButton);
        answerButtons = new Button[]{
                findViewById(R.id.answerOneButton),
                findViewById(R.id.answerTwoButton),
                findViewById(R.id.answerThreeButton),
                findViewById(R.id.answerFourButton)
        };

        for (int i = 0; i < answerButtons.length; i++) {
            final int answerIndex = i;
            answerButtons[i].setOnClickListener(view -> selectAnswer(answerIndex));
        }

        backButton.setOnClickListener(view -> finish());
        submitButton.setOnClickListener(view -> submitAnswer());
        nextButton.setOnClickListener(view -> moveNext());

        showQuestion();
    }

    private void showQuestion() {
        Question question = questions[currentQuestionIndex];
        submitted = false;
        selectedAnswerIndex = -1;

        String userName = getIntent().getStringExtra(MainActivity.KEY_USER_NAME);
        if (userName == null || userName.trim().isEmpty()) {
            userName = getSharedPreferences(MainActivity.PREFS_NAME, MODE_PRIVATE)
                    .getString(MainActivity.KEY_USER_NAME, getString(R.string.default_user_name));
        }
        welcomeText.setText(getString(R.string.welcome_user, userName));
        questionTitleText.setText(question.getTitle());
        questionDetailText.setText(question.getDetail());

        String[] answers = question.getAnswers();
        for (int i = 0; i < answerButtons.length; i++) {
            answerButtons[i].setText(answers[i]);
            answerButtons[i].setEnabled(true);
            answerButtons[i].setClickable(true);
            answerButtons[i].setBackgroundResource(R.drawable.answer_default);
            answerButtons[i].setCompoundDrawablesWithIntrinsicBounds(
                    R.drawable.ic_radio_empty,
                    0,
                    0,
                    0
            );
            answerButtons[i].setTextColor(Color.BLACK);
        }

        submitButton.setEnabled(true);
        submitButton.setVisibility(View.VISIBLE);
        nextButton.setEnabled(false);
        nextButton.setVisibility(View.GONE);
        updateProgress();
    }

    private void selectAnswer(int answerIndex) {
        if (submitted) {
            return;
        }

        selectedAnswerIndex = answerIndex;
        for (int i = 0; i < answerButtons.length; i++) {
            answerButtons[i].setBackgroundResource(
                    i == answerIndex ? R.drawable.answer_selected : R.drawable.answer_default
            );
            answerButtons[i].setCompoundDrawablesWithIntrinsicBounds(
                    i == answerIndex ? R.drawable.ic_radio_selected : R.drawable.ic_radio_empty,
                    0,
                    0,
                    0
            );
        }
    }

    private void submitAnswer() {
        if (selectedAnswerIndex == -1) {
            Toast.makeText(this, R.string.choose_answer_message, Toast.LENGTH_SHORT).show();
            return;
        }

        submitted = true;
        submitButton.setEnabled(false);
        submitButton.setVisibility(View.GONE);
        nextButton.setEnabled(true);
        nextButton.setVisibility(View.VISIBLE);

        int correctIndex = questions[currentQuestionIndex].getCorrectIndex();
        if (selectedAnswerIndex == correctIndex) {
            score++;
        }

        for (int i = 0; i < answerButtons.length; i++) {
            answerButtons[i].setClickable(false);
            if (i == correctIndex) {
                answerButtons[i].setBackgroundResource(R.drawable.answer_correct);
                answerButtons[i].setCompoundDrawablesWithIntrinsicBounds(
                        R.drawable.ic_answer_correct,
                        0,
                        0,
                        0
                );
            } else if (i == selectedAnswerIndex) {
                answerButtons[i].setBackgroundResource(R.drawable.answer_incorrect);
                answerButtons[i].setCompoundDrawablesWithIntrinsicBounds(
                        R.drawable.ic_answer_incorrect,
                        0,
                        0,
                        0
                );
            } else {
                answerButtons[i].setBackgroundResource(R.drawable.answer_default);
                answerButtons[i].setCompoundDrawablesWithIntrinsicBounds(
                        R.drawable.ic_radio_empty,
                        0,
                        0,
                        0
                );
            }
        }

        updateProgress();
    }

    private void moveNext() {
        if (currentQuestionIndex == questions.length - 1) {
            Intent intent = new Intent(this, ResultsActivity.class);
            intent.putExtra(EXTRA_SCORE, score);
            intent.putExtra(EXTRA_TOTAL, questions.length);
            startActivity(intent);
            finish();
            return;
        }

        currentQuestionIndex++;
        showQuestion();
    }

    private void updateProgress() {
        int currentQuestionNumber = currentQuestionIndex + 1;
        progressBar.setMax(questions.length);
        progressBar.setProgress(currentQuestionNumber);
        progressText.setText(getString(
                R.string.progress_status,
                currentQuestionNumber,
                questions.length
        ));
    }
}
