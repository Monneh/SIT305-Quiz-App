package com.example.sit305quizapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.view.WindowManager;
import android.content.Context;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {
    public static final String PREFS_NAME = "sit305_quiz_prefs";
    public static final String KEY_USER_NAME = "user_name";

    private EditText nameInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        Button startButton = findViewById(R.id.startButton);

        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        nameInput.setText(preferences.getString(KEY_USER_NAME, ""));
        nameInput.setSelection(nameInput.getText().length());
        nameInput.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);

        startButton.setOnClickListener(view -> startQuiz());
    }

    private void startQuiz() {
        String name = nameInput.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, R.string.enter_name_message, Toast.LENGTH_SHORT).show();
            return;
        }

        getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
                .edit()
                .putString(KEY_USER_NAME, name)
                .apply();

        InputMethodManager inputMethodManager =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(nameInput.getWindowToken(), 0);
        }

        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra(KEY_USER_NAME, name);
        startActivity(intent);
    }
}
