package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private static final char ADDITION = '+';
    private static final char SUBTRACTION = '-';
    private static final char MULTIPLICATION = '*';
    private static final char DIVISION = '/';
    private static final char PERCENTAGE = '%';

    private char currentSymbol;

    private double firstValue = Double.NaN;
    private double secondValue;
    private TextView inputDisplay, outputDisplay;
    private DecimalFormat decimalFormat;
    private MaterialButton button0, button1, button2, button3, button4, button5, button6, button7, button8, button9,
            buttonPoint, buttonAdd, buttonSubtract, buttonMultiply, buttonDivide, buttonOff, buttonClear, buttonPercent, buttonEqual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        decimalFormat = new DecimalFormat("#.##########");

        inputDisplay = findViewById(R.id.input);
        outputDisplay = findViewById(R.id.output);

        // Button calculator nya
        button0 = findViewById(R.id.btn0);
        button1 = findViewById(R.id.btn1);
        button2 = findViewById(R.id.btn2);
        button3 = findViewById(R.id.btn3);
        button4 = findViewById(R.id.btn4);
        button5 = findViewById(R.id.btn5);
        button6 = findViewById(R.id.btn6);
        button7 = findViewById(R.id.btn7);
        button8 = findViewById(R.id.btn8);
        button9 = findViewById(R.id.btn9);
        buttonPoint = findViewById(R.id.btnPoint);
        buttonAdd = findViewById(R.id.add);
        buttonSubtract = findViewById(R.id.subtract);
        buttonMultiply = findViewById(R.id.multiply);
        buttonDivide = findViewById(R.id.division);
        buttonPercent = findViewById(R.id.percent);
        buttonOff = findViewById(R.id.off);
        buttonClear = findViewById(R.id.clear);
        buttonEqual = findViewById(R.id.equal);

        button0.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "0"));
        button1.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "1"));
        button2.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "2"));
        button3.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "3"));
        button4.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "4"));
        button5.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "5"));
        button6.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "6"));
        button7.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "7"));
        button8.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "8"));
        button9.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "9"));
        buttonPoint.setOnClickListener(v -> inputDisplay.setText(inputDisplay.getText() + "."));


        buttonAdd.setOnClickListener(v -> {
            prepareCalculation();
            currentSymbol = ADDITION;
        });

        buttonSubtract.setOnClickListener(v -> {
            prepareCalculation();
            currentSymbol = SUBTRACTION;
        });

        buttonMultiply.setOnClickListener(v -> {
            prepareCalculation();
            currentSymbol = MULTIPLICATION;
        });

        buttonDivide.setOnClickListener(v -> {
            prepareCalculation();
            currentSymbol = DIVISION;
        });

        buttonPercent.setOnClickListener(v -> {
            prepareCalculation();
            currentSymbol = PERCENTAGE;
        });

        buttonEqual.setOnClickListener(v -> computeCalculation());

        buttonClear.setOnClickListener(v -> {
            firstValue = Double.NaN;
            secondValue = Double.NaN;
            inputDisplay.setText("");
            outputDisplay.setText("");
        });

        buttonOff.setOnClickListener(v -> finish()); // buat menutup aplikasi
    }

    private void prepareCalculation() {
        if (!inputDisplay.getText().toString().isEmpty()) {
            try {

                if (Double.isNaN(firstValue)) {
                    firstValue = Double.parseDouble(inputDisplay.getText().toString());
                }

                // Update the top display to show the user what they've entered
                outputDisplay.setText(decimalFormat.format(firstValue) + " _");
                inputDisplay.setText("");

            } catch (NumberFormatException e) {
                outputDisplay.setText("Error");
            }
        }
    }

    private void computeCalculation() {
        if (!Double.isNaN(firstValue) && !inputDisplay.getText().toString().isEmpty()) {
            try {
                secondValue = Double.parseDouble(inputDisplay.getText().toString());

                outputDisplay.setText(decimalFormat.format(firstValue) + " " + currentSymbol + " " + decimalFormat.format(secondValue));

                switch (currentSymbol) {
                    case ADDITION:
                        firstValue = this.firstValue + secondValue;
                        break;
                    case SUBTRACTION:
                        firstValue = this.firstValue - secondValue;
                        break;
                    case MULTIPLICATION:
                        firstValue = this.firstValue * secondValue;
                        break;
                    case DIVISION:
                        if (secondValue == 0) {
                            outputDisplay.setText("Cannot divide by zero");
                            return;
                        }
                        firstValue = this.firstValue / secondValue;
                        break;
                    case PERCENTAGE:
                        firstValue = (this.firstValue / 100) * secondValue;
                        break;
                }

                inputDisplay.setText(decimalFormat.format(firstValue));

            } catch (NumberFormatException e) {
                outputDisplay.setText("Error");
            }
        }
    }
}