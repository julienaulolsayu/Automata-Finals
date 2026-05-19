package com.example.automatafinals;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    // Splash screen duration (milliseconds)
    private static final int SPLASH_TIME = 2500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Replace with your actual XML filename
        setContentView(R.layout.activity_splash);

        // Optional:
        // Change student info dynamically
        // TextView tvStudentInfo = findViewById(R.id.tvStudentInfo);
        // tvStudentInfo.setText("Juliene Hernandez · BSCS · Your School");

        // Delay then open Home/Main screen
        new Handler().postDelayed(() -> {

            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);

            // Close splash so user can't go back to it
            finish();

        }, SPLASH_TIME);
    }
}