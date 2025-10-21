package com.example.aktywnosczadanie3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultQuizActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_quiz);

        TextView textView = findViewById(R.id.textViewResult);
        String name = getIntent().getStringExtra("userName");
        int score = getIntent().getIntExtra("score", 0);

        textView.setText("Gratulacje " + name + ", zdobyłeś " + score + " punktów!");
    }
}