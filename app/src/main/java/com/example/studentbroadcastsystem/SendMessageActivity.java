package com.example.studentbroadcastsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SendMessageActivity extends AppCompatActivity {

    EditText messageBox;
    Button sendBtn;

    DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_message);

        messageBox = findViewById(R.id.messageBox);
        sendBtn = findViewById(R.id.sendBtn);

        database = FirebaseDatabase.getInstance().getReference("messages");

        sendBtn.setOnClickListener(v -> {

            String message = messageBox.getText().toString();

            database.push().setValue(message);

            Toast.makeText(this,"Message Sent",Toast.LENGTH_SHORT).show();

            messageBox.setText("");

        });

    }
}