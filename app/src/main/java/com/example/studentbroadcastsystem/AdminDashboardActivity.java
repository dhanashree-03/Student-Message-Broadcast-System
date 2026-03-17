package com.example.studentbroadcastsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    Button sendMessageBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        sendMessageBtn = findViewById(R.id.sendMessageBtn);

        sendMessageBtn.setOnClickListener(v -> {

            startActivity(new Intent(AdminDashboardActivity.this,
                    SendMessageActivity.class));

        });

    }
}