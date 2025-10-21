package com.example.aktywnosczadanie4;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        TextView textView = findViewById(R.id.textViewDisplay);
        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", 0);

        textView.setText("Imię: " + name + ", Wiek: " + age);
    }
}