package com.example.aktywnosczadanie5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class SwitchActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_switch);

        final Switch premiumSwitch = findViewById(R.id.switchPremium);
        Button saveButton = findViewById(R.id.buttonSave);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean isPremium = premiumSwitch.isChecked();
                Intent intent = new Intent(SwitchActivity.this, DisplaySwitchActivity.class);
                intent.putExtra("premium", isPremium);
                startActivity(intent);
            }
        });
    }
}