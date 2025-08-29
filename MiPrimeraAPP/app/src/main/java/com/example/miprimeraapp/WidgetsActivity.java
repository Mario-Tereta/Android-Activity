package com.example.miprimeraapp;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WidgetsActivity extends AppCompatActivity {

    CheckBox checkBox1, checkBox2;
    Switch switch1;
    Button btnVolverMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_widgets);

        // Vinculamos los elementos
        checkBox1 = findViewById(R.id.checkBox1);
        checkBox2 = findViewById(R.id.checkBox2);
        switch1 = findViewById(R.id.switch1);
        btnVolverMain = findViewById(R.id.btnVolverMain);

        //  acción con un CheckBox
        checkBox1.setOnClickListener(v -> {
            if (checkBox1.isChecked()) {
                Toast.makeText(this, "Opción 1 seleccionada", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Opción 1 desmarcada", Toast.LENGTH_SHORT).show();
            }
        });

        // acción con Switch
        switch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Modo oscuro activado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Modo oscuro desactivado", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón para volver al MainActivity
        btnVolverMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(WidgetsActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}