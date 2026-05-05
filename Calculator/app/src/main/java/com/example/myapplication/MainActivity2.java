package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private TextView tvDisplay;
    private double firstValue = Double.NaN;
    private double secondValue;
    private String currentAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        tvDisplay = findViewById(R.id.tvDisplay);

        setupButtons();
    }

    private void setupButtons() {
        int[] numberButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            if (tvDisplay.getText().toString().equals("0")) {
                tvDisplay.setText(b.getText());
            } else {
                tvDisplay.append(b.getText());
            }
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberListener);
        }

        findViewById(R.id.btnAdd).setOnClickListener(v -> compute("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> compute("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> compute("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> compute("/"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            calculate();
            currentAction = null;
        });

        findViewById(R.id.btnC).setOnClickListener(v -> {
            firstValue = Double.NaN;
            secondValue = Double.NaN;
            tvDisplay.setText("0");
        });
    }

    private void compute(String action) {
        if (!Double.isNaN(firstValue)) {
            calculate();
        } else {
            firstValue = Double.parseDouble(tvDisplay.getText().toString());
        }
        currentAction = action;
        tvDisplay.setText("0");
    }

    private void calculate() {
        if (!Double.isNaN(firstValue)) {
            secondValue = Double.parseDouble(tvDisplay.getText().toString());

            switch (currentAction) {
                case "+":
                    firstValue = firstValue + secondValue;
                    break;
                case "-":
                    firstValue = firstValue - secondValue;
                    break;
                case "*":
                    firstValue = firstValue * secondValue;
                    break;
                case "/":
                    if (secondValue != 0) {
                        firstValue = firstValue / secondValue;
                    } else {
                        tvDisplay.setText("Error");
                        firstValue = Double.NaN;
                        return;
                    }
                    break;
            }
            tvDisplay.setText(String.valueOf(firstValue));
        }
    }
}
