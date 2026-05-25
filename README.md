# SIT305 Quiz App

Android multiple-choice quiz app built with Java and XML layouts.

## Features

- Start screen with user name input.
- User name is saved with `SharedPreferences`.
- Five-question maths quiz.
- Four answer options per question.
- Submit button checks the selected answer.
- Correct answer turns green.
- Incorrect selected answer turns red.
- Answers lock after submission.
- Progress bar shows quiz progress.
- Results screen shows the final score.
- Take New Quiz returns to the start screen and keeps the saved name.
- Finish closes the app.

## Key Files

- `app/src/main/java/com/example/sit305quizapp/MainActivity.java`
- `app/src/main/java/com/example/sit305quizapp/QuizActivity.java`
- `app/src/main/java/com/example/sit305quizapp/ResultsActivity.java`
- `app/src/main/java/com/example/sit305quizapp/QuizBank.java`
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/layout/activity_quiz.xml`
- `app/src/main/res/layout/activity_results.xml`

## How to Run

1. Open the project folder in Android Studio.
2. Wait for Gradle sync to finish.
3. Run the app on an emulator or Android device.
