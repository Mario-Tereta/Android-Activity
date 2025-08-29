package com.example.miprimeraapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnText, btnButtons, btnWidgets, btnImages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular vistas
        btnText = findViewById(R.id.btnText);
        btnButtons = findViewById(R.id.btnButtons);
        btnWidgets = findViewById(R.id.btnWidgets);
        btnImages = findViewById(R.id.btnImages);

        // Navegar a TextActivity
        btnText.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TextActivity.class);
            startActivity(intent);
        });

        // Navegar a ButtonActivity
        btnButtons.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ButtonActivity.class);
            startActivity(intent);
        });

        // Navegar a WidgetsActivity
        btnWidgets.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WidgetsActivity.class);
            startActivity(intent);
        });

        // Navegar a ImageActivity
        btnImages.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ImageActivity.class);
            startActivity(intent);
        });
    }
}