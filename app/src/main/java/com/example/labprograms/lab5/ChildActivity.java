package com.example.labprograms.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.labprograms.R;

public class ChildActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_child);

        EditText edtName = findViewById(R.id.edtName);
        Button btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            String name = edtName.getText().toString();

            Intent result = new Intent();
            result.putExtra("name", name);

            setResult(RESULT_OK, result);
            finish();
        });
    }
}