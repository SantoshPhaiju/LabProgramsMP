package com.example.labprograms.lab2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.labprograms.R;

public class StudentRegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_registration);

        EditText name = findViewById(R.id.name);
        EditText email = findViewById(R.id.email);
        CheckBox check = findViewById(R.id.check);
        Button submit = findViewById(R.id.submit);

        submit.setOnClickListener(v -> {
            if (name.getText().toString().isEmpty()
                    || email.getText().toString().isEmpty()
                    || !check.isChecked()) {

                Toast.makeText(this, "Fill all fields",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Registration Successful",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}