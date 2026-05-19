package com.example.automatafinals;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class TribonacciActivity extends AppCompatActivity {

    private TextInputLayout tilTerms;
    private TextInputEditText etTerms;

    private MaterialButton btnCompute, btnTryAgain;

    private LinearLayout layoutResult;

    private TextView tvInputSummary, tvSequence;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tribonacci);

        tilTerms = findViewById(R.id.tilTerms);
        etTerms = findViewById(R.id.etTerms);

        btnCompute = findViewById(R.id.btnCompute);
        btnTryAgain = findViewById(R.id.btnTryAgain);

        layoutResult = findViewById(R.id.layoutResult);

        tvInputSummary = findViewById(R.id.tvInputSummary);
        tvSequence = findViewById(R.id.tvSequence);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnCompute.setOnClickListener(v -> generateTribonacci());
        btnTryAgain.setOnClickListener(v -> clearFields());

        // REAL-TIME 0 BLOCK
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

    private void generateTribonacci() {

        String input = etTerms.getText().toString().trim();

        if (TextUtils.isEmpty(input)) {
            tilTerms.setError("Enter number of terms");
            return;
        }

        if (input.equals("0")) {
            tilTerms.setError("0 is not allowed");
            return;
        }

        int n;

        try {
            n = Integer.parseInt(input);
        } catch (Exception e) {
            tilTerms.setError("Invalid number");
            return;
        }

        if (n > 50) {
            tilTerms.setError("Max is 50 terms");
            return;
        }

        if (n < 3) {
            tilTerms.setError("Minimum is 3");
            return;
        }

        // TRIBONACCI CORE
        long a = 0, b = 0, c = 1;

        StringBuilder seq = new StringBuilder();

        if (n >= 1) seq.append(a);
        if (n >= 2) seq.append(", ").append(b);
        if (n >= 3) seq.append(", ").append(c);

        for (int i = 4; i <= n; i++) {
            long next = a + b + c;

            seq.append(", ").append(next);

            a = b;
            b = c;
            c = next;
        }

        tvInputSummary.setText("The number of terms is: " + n);
        tvSequence.setText(seq.toString());

        layoutResult.setVisibility(android.view.View.VISIBLE);
    }

    private void clearFields() {
        etTerms.setText("");
        tilTerms.setError(null);
        layoutResult.setVisibility(android.view.View.GONE);
        etTerms.requestFocus();
    }
}