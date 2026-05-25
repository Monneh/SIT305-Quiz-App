package com.example.sit305quizapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ResultsActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        TextView congratulationsText = findViewById(R.id.congratulationsText);
        TextView scoreText = findViewById(R.id.scoreText);
        Button newQuizButton = findViewById(R.id.newQuizButton);
        Button finishButton = findViewById(R.id.finishButton);

        String name = getSharedPreferences(MainActivity.PREFS_NAME, MODE_PRIVATE)
                .getString(MainActivity.KEY_USER_NAME, getString(R.string.default_user_name));
        int score = getIntent().getIntExtra(QuizActivity.EXTRA_SCORE, 0);
        int total = getIntent().getIntExtra(QuizActivity.EXTRA_TOTAL, 0);

        congratulationsText.setText(getString(R.string.congratulations, name));
        scoreText.setText(getString(R.string.score_format, score, total));

        newQuizButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        finishButton.setOnClickListener(view -> finishAffinity());
    }
}
