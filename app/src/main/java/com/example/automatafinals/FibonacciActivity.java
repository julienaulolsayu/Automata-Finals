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

public class FibonacciActivity extends AppCompatActivity {

    private TextInputLayout tilTerms;
    private TextInputEditText etTerms;

    private MaterialButton btnCompute, btnTryAgain;

    private LinearLayout layoutResult;

    private TextView tvInputSummary,   tvSequence;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fibonacci);

        tilTerms = findViewById(R.id.tilTerms);
        etTerms = findViewById(R.id.etTerms);

        btnCompute = findViewById(R.id.btnCompute);
        btnTryAgain = findViewById(R.id.btnTryAgain);

        layoutResult = findViewById(R.id.layoutResult);

        tvInputSummary = findViewById(R.id.tvInputSummary);
        tvSequence = findViewById(R.id.tvSequence);

        btnCompute.setOnClickListener(v -> generateFibonacci());
        btnTryAgain.setOnClickListener(v -> clearFields());

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        etTerms.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String input = s.toString();

                if (input.equals("0")) {
                    etTerms.setText("");
                    tilTerms.setError("0 is not allowed");
                } else {
                    tilTerms.setError(null);
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
    }

    private void generateFibonacci() {

        String input = etTerms.getText().toString().trim();

        // Empty check
        if (TextUtils.isEmpty(input)) {
            tilTerms.setError("Enter number of terms");
            return;
        }

        // Block zero
        if (input.equals("0")) {
            etTerms.post(() -> etTerms.setText(""));
            tilTerms.setError("0 is not allowed");
        }

        int n;

        try {
            n = Integer.parseInt(input);
        } catch (Exception e) {
            tilTerms.setError("Invalid number");
            return;
        }

        // MUST be >= 2
        if (n < 2) {
            tilTerms.setError("Minimum is 2");
            return;
        }

        // Fibonacci logic
        long a = 0, b = 1;

        StringBuilder seq = new StringBuilder();

        seq.append(a).append(", ").append(b);

        for (int i = 3; i <= n; i++) {
            long next = a + b;
            seq.append(", ").append(next);

            a = b;
            b = next;
        }

        // Output
        tvInputSummary.setText("The number of terms is: " + n);

        tvSequence.setText(seq.toString());

        layoutResult.setVisibility(View.VISIBLE);
    }

    private void clearFields() {
        etTerms.setText("");
        tilTerms.setError(null);

        layoutResult.setVisibility(View.GONE);

        etTerms.requestFocus();
    }
}