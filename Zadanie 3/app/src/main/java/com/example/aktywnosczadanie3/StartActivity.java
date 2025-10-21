package com.example.aktywnosczadanie3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class StartActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        final EditText editName = findViewById(R.id.editTextName);
        Button startQuiz = findViewById(R.id.buttonStartQuiz);

        startQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editName.getText().toString();
                Intent intent = new Intent(StartActivity.this, QuizActivity.class);
                intent.putExtra("userName", name);
                startActivity(intent);
            }
        });
    }
}