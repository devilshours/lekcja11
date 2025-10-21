package com.example.aktywnosczadanie5;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplaySwitchActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_display_switch);

        TextView textView = findViewById(R.id.textViewPremium);

        boolean isPremium = getIntent().getBooleanExtra("premium", false);

        if (isPremium) {
            textView.setText("Ustawienia premium: Włączone");
        } else {
            textView.setText("Ustawienia premium: Wyłączone");
        }
    }
}