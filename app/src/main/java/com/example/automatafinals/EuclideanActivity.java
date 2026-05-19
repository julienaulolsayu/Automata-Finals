package com.example.automatafinals;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class EuclideanActivity extends AppCompatActivity {

    private TextInputLayout tilA, tilB;
    private TextInputEditText etA, etB;

    private MaterialButton btnCompute, btnTryAgain;

    private LinearLayout layoutResult;


    private TextView tvSteps;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Replace with your actual XML filename
        setContentView(R.layout.activity_euclidean);

        // Input Layouts
        tilA = findViewById(R.id.tilA);
        tilB = findViewById(R.id.tilB);

        // EditTexts
        etA = findViewById(R.id.etA);
        etB = findViewById(R.id.etB);

        // Buttons
        btnCompute = findViewById(R.id.btnCompute);
        btnTryAgain = findViewById(R.id.btnTryAgain);

        // Result Layout
        layoutResult = findViewById(R.id.layoutResult);


        tvSteps = findViewById(R.id.tvSteps);

        // Compute button
        btnCompute.setOnClickListener(v -> computeGCD());


        // Try Again button
        btnTryAgain.setOnClickListener(v -> clearFields());

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        setupLiveValidation(etA, tilA);
        setupLiveValidation(etB, tilB);

    }
    private void setupLiveValidation(TextInputEditText editText, TextInputLayout layout) {

        editText.addTextChangedListener(new android.text.TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String input = s.toString().trim();

                if (input.isEmpty()) {
                    layout.setError(null);
                    return;
                }

                if (input.equals("0")) {
                    layout.setError("0 is not allowed");
                } else {
                    layout.setError(null);
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
    }

    private void computeGCD() {

        String aStr = etA.getText().toString().trim();
        String bStr = etB.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(aStr)) {
            tilA.setError("Enter first number");
            return;
        } else {
            tilA.setError(null);
        }

        if (TextUtils.isEmpty(bStr)) {
            tilB.setError("Enter second number");
            return;
        } else {
            tilB.setError(null);
        }

        int a = Integer.parseInt(aStr);
        int b = Integer.parseInt(bStr);

        if (a == 0 || b == 0) {
            tilA.setError("0 is not allowed");
            tilB.setError("0 is not allowed");
            return;
        }

        int originalA = a;
        int originalB = b;

        StringBuilder steps = new StringBuilder();

        // =========================
        // EUCLIDEAN ALGORITHM
        // =========================
        while (b != 0) {

            int quotient = a / b;
            int remainder = a % b;

            steps.append(a)
                    .append(" = ")
                    .append(b)
                    .append(" (")
                    .append(quotient)
                    .append(") + ")
                    .append(remainder)
                    .append("\n");

            a = b;
            b = remainder;
        }

        int gcd = a;

        // LCM formula
        int lcm = (originalA * originalB) / gcd;

        // =========================
        // OUTPUT FORMAT (SOLUTION STYLE)
        // =========================


        StringBuilder solution = new StringBuilder();

        solution.append(steps.toString()).append("\n");

        solution.append("The integers are ")
                .append(originalA)
                .append(" and ")
                .append(originalB)
                .append("\n");

        solution.append("The greatest common divisor of ")
                .append(originalA)
                .append(" and ")
                .append(originalB)
                .append(" is ")
                .append(gcd)
                .append("\n");

        solution.append("The least common multiple of ")
                .append(originalA)
                .append(" and ")
                .append(originalB)
                .append(" is ")
                .append(lcm)
                .append(".");

        // Display

        tvSteps.setText(solution.toString());

        layoutResult.setVisibility(View.VISIBLE);
    }

    private void clearFields() {

        etA.setText("");
        etB.setText("");

        tilA.setError(null);
        tilB.setError(null);

        layoutResult.setVisibility(View.GONE);

        etA.requestFocus();
    }
}
