package com.example.studentbroadcastsystem;

import android.os.Bundle;
import android.os.Message;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FacultyDashboardActivity extends AppCompatActivity {

    EditText messageBox;
    Button sendButton;

    DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faculty_dashboard);

        messageBox = findViewById(R.id.messageBox);
        sendButton = findViewById(R.id.sendButton);

        database = FirebaseDatabase.getInstance().getReference("messages");

        sendButton.setOnClickListener(v -> {

            String msg = messageBox.getText().toString();

            if(msg.isEmpty()){
                Toast.makeText(this,"Enter message",Toast.LENGTH_SHORT).show();
                return;
            }

            Message message = new Message();

            database.push().setValue(message);

            messageBox.setText("");

            Toast.makeText(this,"Message Sent",Toast.LENGTH_SHORT).show();

        });
    }
}