
package com.sporttraining.pro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EntrenamientoActivity extends AppCompatActivity {

    EditText etNombreSesion, etDuracion, etZona, etObjetivo;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entrenamiento);

        etNombreSesion = findViewById(R.id.etNombreSesion);
        etDuracion = findViewById(R.id.etDuracion);
        etZona = findViewById(R.id.etZona);
        etObjetivo = findViewById(R.id.etObjetivo);

        btnGuardar = findViewById(R.id.btnGuardarEntrenamiento);

        btnGuardar.setOnClickListener(v -> {

            if (etNombreSesion.getText().toString().trim().isEmpty()
                    || etDuracion.getText().toString().trim().isEmpty()
                    || etZona.getText().toString().trim().isEmpty()
                    || etObjetivo.getText().toString().trim().isEmpty()) {

                Toast.makeText(this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Entrenamiento registrado correctamente",
                        Toast.LENGTH_LONG).show();

                etNombreSesion.setText("");
                etDuracion.setText("");
                etZona.setText("");
                etObjetivo.setText("");
            }
        });
    }
}
