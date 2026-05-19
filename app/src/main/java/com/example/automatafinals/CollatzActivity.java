package com.example.automatafinals;


import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class CollatzActivity extends AppCompatActivity {

    private TextInputLayout tilN;
    private TextInputEditText etN;

    private MaterialButton btnCompute, btnTryAgain;

    private LinearLayout layoutResult;

    private TextView tvInputSummary;
    private TextView tvStoppingTime;
    private TextView tvPeak;
    private TextView tvSequence;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Change this to your XML filename
        setContentView(R.layout.activity_collatz);

        // Input
        tilN = findViewById(R.id.tilN);
        etN = findViewById(R.id.etN);

        // Buttons
        btnCompute = findViewById(R.id.btnCompute);
        btnTryAgain = findViewById(R.id.btnTryAgain);

        // Result Layout
        layoutResult = findViewById(R.id.layoutResult);

        // Result TextViews
        tvInputSummary = findViewById(R.id.tvInputSummary);
        tvStoppingTime = findViewById(R.id.tvStoppingTime);
        tvPeak = findViewById(R.id.tvPeak);
        tvSequence = findViewById(R.id.tvSequence);

        // Compute Button
        btnCompute.setOnClickListener(v -> generateSequence());




        // Try Again Button
        btnTryAgain.setOnClickListener(v -> clearFields());

        // Back Button
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        setupLiveValidation(etN, tilN);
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

                try {
                    long value = Long.parseLong(input);

                    if (value <= 0) {
                        layout.setError("Please enter a positive integer");
                        return;
                    }

                    if (value % 2 == 0) {
                        layout.setError("Even numbers are not allowed");
                        return;
                    }

                    layout.setError(null);

                } catch (Exception e) {
                    layout.setError("Invalid number");
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
    }
    private void generateSequence() {

        String input = etN.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(input)) {
            tilN.setError("Enter a number");
            return;
        } else {
            tilN.setError(null);
        }

        long n = Long.parseLong(input);

        if (n <= 0) {
            tilN.setError("Please enter a positive integer");
            return;
        }

        // NEW RULE: no even numbers allowed
        if (n % 2 == 0) {
            tilN.setError("Even numbers are not allowed. Please enter an odd number.");
            return;
        }

        long originalN = n;

        StringBuilder sequence = new StringBuilder();
        int steps = 0;
        long peak = n;

        sequence.append(n);

        // Collatz Sequence
        while (n != 1) {

            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = (3 * n) + 1;
            }

            sequence.append(" → ").append(n);

            if (n > peak) {
                peak = n;
            }

            steps++;
        }

        // Stopping Time
        tvStoppingTime.setText(String.valueOf(steps));

        // Peak Value
        tvPeak.setText(String.valueOf(peak));

        // Sequence
        tvSequence.setText(sequence.toString());

        // Show Results
        layoutResult.setVisibility(View.VISIBLE);
    }

    private void clearFields() {

        etN.setText("");

        tilN.setError(null);

        layoutResult.setVisibility(View.GONE);

        etN.requestFocus();
    }
}
