package com.example.studentbroadcastsystem;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.DatabaseError;

import java.util.ArrayList;

public class StudentDashboardActivity extends AppCompatActivity {

    ListView messageList;

    DatabaseReference database;

    ArrayList<String> messages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        messageList = findViewById(R.id.messageList);

        messages = new ArrayList<>();

        database = FirebaseDatabase.getInstance().getReference("messages");

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        messages);

        messageList.setAdapter(adapter);

        database.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot snapshot) {

                messages.clear();

                for (DataSnapshot data : snapshot.getChildren()) {

                    String msg = data.getValue(String.class);

                    messages.add(msg);

                }

                adapter.notifyDataSetChanged();

            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });

    }
}