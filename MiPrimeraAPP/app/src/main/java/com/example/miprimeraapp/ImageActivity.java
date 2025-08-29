package com.example.miprimeraapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ImageActivity extends AppCompatActivity {

    Button btnVolverMain;
    ImageView imgLogo, imgEjemplo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image);

        // Vinculamos las vistas
        btnVolverMain = findViewById(R.id.btnVolverMain);
        imgLogo = findViewById(R.id.imgLogo);
        imgEjemplo = findViewById(R.id.imgEjemplo);

        // acción al hacer clic en la primera imagen
        imgLogo.setOnClickListener(v ->
                Toast.makeText(this, "Hiciste clic en el Logo", Toast.LENGTH_SHORT).show()
        );

        // acción al hacer clic en la segunda imagen
        imgEjemplo.setOnClickListener(v ->
                Toast.makeText(this, "Hiciste clic en la Imagen de ejemplo", Toast.LENGTH_SHORT).show()
        );

        // Botón para volver al MainActivity
        btnVolverMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ImageActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}