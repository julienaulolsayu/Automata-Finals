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

public class LucasActivity extends AppCompatActivity {

    private TextInputLayout tilTerms;
    private TextInputEditText etTerms;

    private MaterialButton btnCompute, btnTryAgain;

    private LinearLayout layoutResult;

    private TextView tvInputSummary, tvSequence;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lucas);

        tilTerms = findViewById(R.id.tilTerms);
        etTerms = findViewById(R.id.etTerms);

        btnCompute = findViewById(R.id.btnCompute);
        btnTryAgain = findViewById(R.id.btnTryAgain);

        layoutResult = findViewById(R.id.layoutResult);

        tvInputSummary = findViewById(R.id.tvInputSummary);


        tvSequence = findViewById(R.id.tvSequence);


        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnCompute.setOnClickListener(v -> generateLucas());
        btnTryAgain.setOnClickListener(v -> clearFields());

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

    private void generateLucas() {

        String input = etTerms.getText().toString().trim();

        if (TextUtils.isEmpty(input)) {
            tilTerms.setError("Enter number of terms");
            return;
        } else {
            tilTerms.setError(null);
        }

        int n = Integer.parseInt(input);

        if (input.equals("0")) {
            etTerms.post(() -> etTerms.setText(""));
            tilTerms.setError("0 is not allowed");
        }

        if (n > 50) {
            tilTerms.setError("Max is 50 terms");
            return;
        }

        long a = 2, b = 1;

        StringBuilder sequence = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sequence.append(a);

            if (i < n - 1) {
                sequence.append(", ");
            }

            long next = a + b;
            a = b;
            b = next;
        }

        long lastTerm = a;

        tvInputSummary.setText("Number of terms = " + n);


        tvSequence.setText(sequence.toString());



        layoutResult.setVisibility(View.VISIBLE);
    }

    private void clearFields() {
        etTerms.setText("");
        tilTerms.setError(null);
        layoutResult.setVisibility(View.GONE);
        etTerms.requestFocus();
    }
}