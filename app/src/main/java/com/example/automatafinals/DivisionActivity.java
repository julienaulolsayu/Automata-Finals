package com.example.automatafinals;

import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class DivisionActivity extends AppCompatActivity {

    // Layouts
    private TextInputLayout tilDividend, tilDivisor;

    // Inputs
    private TextInputEditText etDividend, etDivisor;

    // Buttons
    private MaterialButton btnCompute, btnTryAgain;

    // Result Containers
    private LinearLayout layoutResult;
    private TextView tvResult, tvQuotient, tvRemainder ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_division);

        // Input Layouts & Fields
        tilDividend = findViewById(R.id.tilDividend);
        tilDivisor = findViewById(R.id.tilDivisor);
        etDividend = findViewById(R.id.etDividend);
        etDivisor = findViewById(R.id.etDivisor);

        // Buttons
        btnCompute = findViewById(R.id.btnCompute);
        btnTryAgain = findViewById(R.id.btnTryAgain);

        // Result Views
        layoutResult = findViewById(R.id.layoutResult);
        tvResult = findViewById(R.id.tvResult);
        tvQuotient = findViewById(R.id.tvQuotient);
        tvRemainder = findViewById(R.id.tvRemainder);

        // Events
        btnCompute.setOnClickListener(v -> computeDivision());
        btnTryAgain.setOnClickListener(v -> clearFields());
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        android.text.TextWatcher watcherDividend = new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String input = s.toString().trim();

                if (input.equals("0")) {
                    tilDividend.setError("0 is not allowed");
                } else {
                    tilDividend.setError(null);
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        };

        android.text.TextWatcher watcherDivisor = new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String input = s.toString().trim();

                if (input.equals("0")) {
                    tilDivisor.setError("0 is not allowed");
                } else {
                    tilDivisor.setError(null);
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        };

        etDividend.addTextChangedListener(watcherDividend);
        etDivisor.addTextChangedListener(watcherDivisor);
    }

    private void computeDivision() {

        String sDividend = etDividend.getText().toString().trim();
        String sDivisor = etDivisor.getText().toString().trim();

        // Validation: empty fields
        if (TextUtils.isEmpty(sDividend)) {
            tilDividend.setError("Enter first integer");
            return;
        } else {
            tilDividend.setError(null);
        }

        if (TextUtils.isEmpty(sDivisor)) {
            tilDivisor.setError("Enter second integer");
            return;
        } else {
            tilDivisor.setError(null);
        }

        int a, b;

        try {
            a = Integer.parseInt(sDividend);
            b = Integer.parseInt(sDivisor);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
            return;
        }

        if (a == 0 || b == 0) {
            tilDividend.setError("0 is not allowed");
            tilDivisor.setError("0 is not allowed");
            return;
        }

        // =========================
        // Division Algorithm RULE
        // Always format: larger = smaller(q) + r
        // =========================

        int dividend = Math.max(a, b);
        int divisor = Math.min(a, b);

        int quotient = dividend / divisor;
        int remainder = dividend % divisor;

        if (remainder < 0) {
            remainder += Math.abs(divisor);
        }

        // =========================
        // OUTPUT (NO STEP-BY-STEP)
        // =========================

        tvResult.setText(dividend + " = " + divisor + "(" + quotient + ") + " + remainder);

        tvQuotient.setText(String.valueOf(quotient));
        tvRemainder.setText(String.valueOf(remainder));


        layoutResult.setVisibility(View.VISIBLE);
    }

    private void clearFields() {
        etDividend.setText("");
        etDivisor.setText("");

        tilDividend.setError(null);
        tilDivisor.setError(null);

        layoutResult.setVisibility(View.GONE);

        etDividend.requestFocus();
    }
}