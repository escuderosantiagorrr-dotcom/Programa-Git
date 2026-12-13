
package com.sporttraining.pro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DeportistasActivity extends AppCompatActivity {

    EditText etNombre, etDocumento, etEdad;
    EditText etDisciplina, etFTP;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deportistas);

        etNombre = findViewById(R.id.etNombre);
        etDocumento = findViewById(R.id.etDocumento);
        etEdad = findViewById(R.id.etEdad);
        etDisciplina = findViewById(R.id.etDisciplina);
        etFTP = findViewById(R.id.etFTP);

        btnGuardar = findViewById(R.id.btnGuardarDeportista);

        btnGuardar.setOnClickListener(v -> {

            String nombre = etNombre.getText().toString().trim();
            String documento = etDocumento.getText().toString().trim();
            String edad = etEdad.getText().toString().trim();
            String disciplina = etDisciplina.getText().toString().trim();
            String ftp = etFTP.getText().toString().trim();

            if (nombre.isEmpty() || documento.isEmpty()
                    || edad.isEmpty() || disciplina.isEmpty()
                    || ftp.isEmpty()) {

                Toast.makeText(this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Deportista registrado correctamente",
                        Toast.LENGTH_LONG).show();

                etNombre.setText("");
                etDocumento.setText("");
                etEdad.setText("");
                etDisciplina.setText("");
                etFTP.setText("");
            }
        });
    }
}

