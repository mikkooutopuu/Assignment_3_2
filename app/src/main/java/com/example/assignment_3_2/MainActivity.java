package com.example.assignment_3_2;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText displayEditText;
    private double storedValue = 0;
    private String pendingOperator = "";
    private boolean newInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        displayEditText = findViewById(R.id.et_display);
        displayEditText.setText("0");

        // Number buttons
        Button btn0 = findViewById(R.id.btn_0);
        Button btn1 = findViewById(R.id.btn_1);
        Button btn2 = findViewById(R.id.btn_2);
        Button btn3 = findViewById(R.id.btn_3);
        Button btn4 = findViewById(R.id.btn_4);
        Button btn5 = findViewById(R.id.btn_5);
        Button btn6 = findViewById(R.id.btn_6);
        Button btn7 = findViewById(R.id.btn_7);
        Button btn8 = findViewById(R.id.btn_8);
        Button btn9 = findViewById(R.id.btn_9);
        Button btnDot = findViewById(R.id.btn_dot);

        // Action buttons
        Button btnPlus = findViewById(R.id.btn_plus);
        Button btnMinus = findViewById(R.id.btn_minus);
        Button btnMultiply = findViewById(R.id.btn_multiply);
        Button btnDivide = findViewById(R.id.btn_divide);
        Button btnEquals = findViewById(R.id.btn_equals);
        Button btnClear = findViewById(R.id.btn_clear);
        Button btnPercent = findViewById(R.id.btn_percent);


        // Listeners
        btn0.setOnClickListener(btnClickListener);
        btn1.setOnClickListener(btnClickListener);
        btn2.setOnClickListener(btnClickListener);
        btn3.setOnClickListener(btnClickListener);
        btn4.setOnClickListener(btnClickListener);
        btn5.setOnClickListener(btnClickListener);
        btn6.setOnClickListener(btnClickListener);
        btn7.setOnClickListener(btnClickListener);
        btn8.setOnClickListener(btnClickListener);
        btn9.setOnClickListener(btnClickListener);
        btnDot.setOnClickListener(btnClickListener);
        btnPlus.setOnClickListener(btnClickListener);
        btnMinus.setOnClickListener(btnClickListener);
        btnMultiply.setOnClickListener(btnClickListener);
        btnDivide.setOnClickListener(btnClickListener);
        btnEquals.setOnClickListener(btnClickListener);
        btnClear.setOnClickListener(btnClickListener);
        btnPercent.setOnClickListener(btnClickListener);

    }

    private View.OnClickListener btnClickListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Button button = (Button) v;
            String btnText = button.getText().toString();

            if (btnText.matches("[0-9]") || btnText.equals(".")) {
                if (newInput) {
                    displayEditText.setText(btnText.equals(".") ? "0." : btnText);
                    newInput = false;
                } else {
                    String current = displayEditText.getText().toString();
                    if (btnText.equals(".") && current.contains(".")) return;
                    if (current.equals("0") && !btnText.equals(".")) {
                        displayEditText.setText(btnText);
                    } else {
                        displayEditText.setText(current + btnText);
                    }
                }
            }
            // Arithmetic operator pressed
            else if (btnText.equals("+") || btnText.equals("-") ||
                     btnText.equals("×") || btnText.equals("÷")) {
                calculate();
                pendingOperator = btnText;
                newInput = true;
            }
            // Equal
            else if (btnText.equals("=")) {
                calculate();
                pendingOperator = "";
                newInput = true;
            }
            // Clear
            else if (btnText.equals("C")) {
                displayEditText.setText("0");
                storedValue = 0;
                pendingOperator = "";
                newInput = true;
            }
            // Percent
            else if (btnText.equals("%")) {
                try {
                    double current = Double.parseDouble(displayEditText.getText().toString());
                    displayEditText.setText(formatResult(current / 100));
                } catch (NumberFormatException e) {
                    displayEditText.setText("0");
                }
                newInput = true;
            }


        }
    };

    private void calculate() {
        String displayText = displayEditText.getText().toString();
        if (displayText.equals(getResources().getString(R.string.error_txt))) return;

        double current;
        try {
            current = Double.parseDouble(displayText);
        } catch (NumberFormatException e) {
            return;
        }

        if (pendingOperator.isEmpty()) {
            storedValue = current;
            return;
        }

        double result = 0;
        switch (pendingOperator) {
            case "+":
                result = storedValue + current;
                break;
            case "-":
                result = storedValue - current;
                break;
            case "×":
                result = storedValue * current;
                break;
            case "÷":
                if (current == 0) {
                    displayEditText.setText(getResources().getString(R.string.error_txt));
                    storedValue = 0;
                    pendingOperator = "";
                    newInput = true;
                    return;
                }
                result = storedValue / current;
                break;
        }
        storedValue = result;
        displayEditText.setText(formatResult(result));
    }

    private String formatResult(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        } else {
            String formatted = String.format("%.10f", value);
            return formatted;
        }
    }
}