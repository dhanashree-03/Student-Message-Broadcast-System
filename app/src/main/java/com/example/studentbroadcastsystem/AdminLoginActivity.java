package com.example.studentbroadcastsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class AdminLoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        email = findViewById(R.id.adminEmail);
        password = findViewById(R.id.adminPassword);
        loginBtn = findViewById(R.id.adminLoginBtn);

        auth = FirebaseAuth.getInstance();

        loginBtn.setOnClickListener(v -> {

            String adminEmail = email.getText().toString();
            String adminPassword = password.getText().toString();

            auth.signInWithEmailAndPassword(adminEmail, adminPassword)
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()) {

                            Toast.makeText(this,"Login Successful",Toast.LENGTH_SHORT).show();

                            startActivity(new Intent(AdminLoginActivity.this,
                                    AdminDashboardActivity.class));

                        }
                        else{

                            Toast.makeText(this,"Login Failed",Toast.LENGTH_SHORT).show();

                        }

                    });

        });

    }
}