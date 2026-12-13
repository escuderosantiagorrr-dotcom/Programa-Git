
package com.sporttraining.pro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CalendarioActivity extends AppCompatActivity {

    EditText etFecha, etActividad, etHora, etDescripcion;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendario);

        etFecha = findViewById(R.id.etFecha);
        etActividad = findViewById(R.id.etActividad);
        etHora = findViewById(R.id.etHora);
        etDescripcion = findViewById(R.id.etDescripcion);
        btnGuardar = findViewById(R.id.btnGuardarActividad);

        btnGuardar.setOnClickListener(v -> {

            if (etFecha.getText().toString().trim().isEmpty()
                    || etActividad.getText().toString().trim().isEmpty()
                    || etHora.getText().toString().trim().isEmpty()
                    || etDescripcion.getText().toString().trim().isEmpty()) {

                Toast.makeText(this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Actividad programada correctamente",
                        Toast.LENGTH_LONG).show();

                etFecha.setText("");
                etActividad.setText("");
                etHora.setText("");
                etDescripcion.setText("");
            }
        });
    }
}


