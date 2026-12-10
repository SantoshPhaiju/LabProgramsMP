package com.example.labprograms.lab4;

import android.os.Bundle;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.labprograms.R;

import net.objecthunter.exp4j.ExpressionBuilder;

import java.text.DecimalFormat;

public class CalculatorActivity extends AppCompatActivity {

    TextView display;
    boolean resultShown = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        display = findViewById(R.id.display);
        GridLayout grid = findViewById(R.id.buttonGrid);

        for (int i = 0; i < grid.getChildCount(); i++) {

            Button button = (Button) grid.getChildAt(i);

            button.setOnClickListener(v -> {
                String value = button.getText().toString();

                if (value.equals("C")) {
                    display.setText("0");
                    resultShown = false;
                }
                else if (value.equals("=")) {
                    calculate();
                }
                else {
                    if (resultShown && !"+-×÷".contains(value)) {
                        display.setText("0");
                    }

                    if (display.getText().toString().equals("0")
                            && !"+-×÷".contains(value)
                            && !value.equals(".")) {
                        display.setText("");
                    }

                    display.append(value);
                    resultShown = false;
                }
            });
        }
    }

    private void calculate() {
        try {
            String expression = display.getText().toString()
                    .replace("×", "*")
                    .replace("÷", "/");

            double result = new ExpressionBuilder(expression)
                    .build().evaluate();

            display.setText(
                    new DecimalFormat("0.########").format(result));

            resultShown = true;

        } catch (Exception e) {
            display.setText("Error");
            resultShown = true;
        }
    }
}