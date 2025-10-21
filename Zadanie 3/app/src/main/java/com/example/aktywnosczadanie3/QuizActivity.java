package com.example.aktywnosczadanie3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        final String name = getIntent().getStringExtra("userName");
        Button finishQuiz = findViewById(R.id.buttonFinishQuiz);

        finishQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int score = 5; // przykładowy wynik
                Intent intent = new Intent(QuizActivity.this, ResultQuizActivity.class);
                intent.putExtra("userName", name);
                intent.putExtra("score", score);
                startActivity(intent);
            }
        });
    }
}