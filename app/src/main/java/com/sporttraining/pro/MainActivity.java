
package com.sporttraining.pro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnDeportistas;
    Button btnEntrenamientos;
    Button btnRendimiento;
    Button btnCalendario;
    Button btnSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Conectar botones
        btnDeportistas = findViewById(R.id.btnDeportistas);
        btnEntrenamientos = findViewById(R.id.btnEntrenamientos);
        btnRendimiento = findViewById(R.id.btnRendimiento);
        btnCalendario = findViewById(R.id.btnCalendario);
        btnSesion = findViewById(R.id.btnSesion);

        // Abrir módulo de deportistas
        btnDeportistas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    DeportistasActivity.class);
            startActivity(intent);
        });

        // Abrir módulo de entrenamientos
        btnEntrenamientos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    EntrenamientoActivity.class);
            startActivity(intent);
        });

        // Abrir módulo de rendimiento
        btnRendimiento.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    RendimientoActivity.class);
            startActivity(intent);
        });

        // Abrir calendario
        btnCalendario.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    CalendarioActivity.class);
            startActivity(intent);
        });

        // Iniciar sesión deportiva
        btnSesion.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    AtletaSesionActivity.class);
            startActivity(intent);
        });
    }
}

