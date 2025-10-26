package com.example.second;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EnterinfoActivity extends AppCompatActivity {

    EditText etName, etEmail, etNumber, etTime, etSection;
    Button btnSubmit;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enterinfo);

        etName = findViewById(R.id.editName);
        etEmail = findViewById(R.id.editEmail);
        etNumber = findViewById(R.id.editNumber);
        etTime = findViewById(R.id.editTime);
        etSection = findViewById(R.id.editSection);
        btnSubmit = findViewById(R.id.btnSubmit);
        dbHelper = new DatabaseHelper(this);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String number = etNumber.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String section = etSection.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || number.isEmpty() || time.isEmpty() || section.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.insertSchedule(name, email, number, time, section);
            Toast.makeText(this, "Schedule saved for Room 201", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
