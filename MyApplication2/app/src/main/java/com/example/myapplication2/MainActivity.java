package com.example.myapplication2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = 0;
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        display.setText("0");
    }

    public void onNumberClick(View view) {
        TextView button = (TextView) view;
        String number = button.getText().toString();

        if (isNewOperation) {
            currentInput = number;
            isNewOperation = false;
        } else {
            currentInput += number;
        }

        display.setText(currentInput);
    }

    public void onOperatorClick(View view) {
        TextView button = (TextView) view;
        String op = button.getText().toString();

        if (!currentInput.isEmpty()) {
            if (!operator.isEmpty()) {
                calculateResult();
            }
            firstValue = Double.parseDouble(currentInput);
            operator = op;
            isNewOperation = true;
        }
    }

    public void onEqualsClick(View view) {
        calculateResult();
    }

    private void calculateResult() {
        if (operator.isEmpty() || currentInput.isEmpty()) {
            return;
        }

        try {
            double secondValue = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstValue + secondValue;
                    break;
                case "−":
                case "-":
                    result = firstValue - secondValue;
                    break;
                case "×":
                case "*":
                    result = firstValue * secondValue;
                    break;
                case "÷":
                case "/":
                    if (secondValue == 0) {
                        display.setText("Error");
                        resetCalculator();
                        return;
                    }
                    result = firstValue / secondValue;
                    break;
            }

            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
                currentInput = String.valueOf((long) result);
            } else {
                display.setText(String.valueOf(result));
                currentInput = String.valueOf(result);
            }

            operator = "";
            isNewOperation = true;

        } catch (Exception e) {
            display.setText("Error");
            resetCalculator();
        }
    }

    public void onClearClick(View view) {
        resetCalculator();
        display.setText("0");
    }

    public void onDecimalClick(View view) {
        if (isNewOperation) {
            currentInput = "0.";
            isNewOperation = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        display.setText(currentInput);
    }

    public void onPercentClick(View view) {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = value / 100;
            currentInput = String.valueOf(value);
            display.setText(currentInput);
        }
    }

    public void onPlusMinusClick(View view) {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            if (currentInput.startsWith("-")) {
                currentInput = currentInput.substring(1);
            } else {
                currentInput = "-" + currentInput;
            }
            display.setText(currentInput);
        }
    }

    public void onSinClick(View view) {
        scientificOperation("sin");
    }

    public void onCosClick(View view) {
        scientificOperation("cos");
    }

    public void onTanClick(View view) {
        scientificOperation("tan");
    }

    public void onLogClick(View view) {
        scientificOperation("log");
    }

    public void onLnClick(View view) {
        scientificOperation("ln");
    }

    public void onSqrtClick(View view) {
        scientificOperation("sqrt");
    }

    public void onSquareClick(View view) {
        scientificOperation("square");
    }

    public void onFactorialClick(View view) {
        scientificOperation("factorial");
    }

    private void scientificOperation(String operation) {
        if (currentInput.isEmpty()) return;

        try {
            double value = Double.parseDouble(currentInput);
            double result = 0;

            switch (operation) {
                case "sin":
                    result = Math.sin(Math.toRadians(value));
                    break;
                case "cos":
                    result = Math.cos(Math.toRadians(value));
                    break;
                case "tan":
                    result = Math.tan(Math.toRadians(value));
                    break;
                case "log":
                    if (value <= 0) {
                        display.setText("Error");
                        resetCalculator();
                        return;
                    }
                    result = Math.log10(value);
                    break;
                case "ln":
                    if (value <= 0) {
                        display.setText("Error");
                        resetCalculator();
                        return;
                    }
                    result = Math.log(value);
                    break;
                case "sqrt":
                    if (value < 0) {
                        display.setText("Error");
                        resetCalculator();
                        return;
                    }
                    result = Math.sqrt(value);
                    break;
                case "square":
                    result = value * value;
                    break;
                case "factorial":
                    if (value < 0 || value != (int) value) {
                        display.setText("Error");
                        resetCalculator();
                        return;
                    }
                    result = factorial((int) value);
                    break;
            }

            currentInput = String.valueOf(result);
            display.setText(currentInput);
            isNewOperation = true;

        } catch (Exception e) {
            display.setText("Error");
            resetCalculator();
        }
    }

    private long factorial(int n) {
        if (n > 20) throw new ArithmeticException("Number too large");
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    private void resetCalculator() {
        currentInput = "";
        operator = "";
        firstValue = 0;
        isNewOperation = true;
    }
}