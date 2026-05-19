package com.example.automatafinals;


import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private CardView cardDivision;
    private CardView cardEuclidean;
    private CardView cardCollatz;
    private CardView cardFibonacci;
    private CardView cardLucas;
    private CardView cardTribonacci;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize cards
        cardDivision = findViewById(R.id.cardDivision);
        cardEuclidean = findViewById(R.id.cardEuclidean);
        cardCollatz = findViewById(R.id.cardCollatz);
        cardFibonacci = findViewById(R.id.cardFibonacci);
        cardLucas = findViewById(R.id.cardLucas);
        cardTribonacci = findViewById(R.id.cardTribonacci);

        // Division Algorithm
        cardDivision.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DivisionActivity.class);
            startActivity(intent);
        });

        // Euclidean Algorithm
        cardEuclidean.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EuclideanActivity.class);
            startActivity(intent);
        });

        // Collatz Sequence
        cardCollatz.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CollatzActivity.class);
            startActivity(intent);
        });

        // Fibonacci Numbers
        cardFibonacci.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FibonacciActivity.class);
            startActivity(intent);
        });

        // Lucas Numbers
        cardLucas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LucasActivity.class);
            startActivity(intent);
        });

        // Tribonacci Numbers
        cardTribonacci.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TribonacciActivity.class);
            startActivity(intent);
        });
    }
}