package com.example.autenticacion_biometrica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.autenticacion_biometrica.viewmodel.AuthViewModel;

public class MainActivity extends AppCompatActivity {
    private AuthViewModel authViewModel;
    private EditText nombreEditText;
    private Spinner nacionalidadSpinner;
    private Spinner metodoSpinner;
    private boolean isInitialSelection = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializar ViewModel
        authViewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        // Inicializar vistas
        nombreEditText = findViewById(R.id.nombreEditText);
        nacionalidadSpinner = findViewById(R.id.nacionalidadSpinner);
        metodoSpinner = findViewById(R.id.metodoSpinner);
        TextView resultadoTextView = findViewById(R.id.resultadoTextView);

        // Configurar logo - usando un icono que existe en Android
        ImageView logoImageView = findViewById(R.id.logoImageView);
        logoImageView.setImageResource(android.R.drawable.ic_menu_myplaces);
        logoImageView.setColorFilter(ContextCompat.getColor(this, android.R.color.holo_blue_dark));

        // Configurar Spinner de nacionalidad
        setupNacionalidadSpinner();

        // Configurar Spinner de método
        setupMetodoSpinner();

        // Observar cambios en el mensaje de estado (optimizado)
        authViewModel.getMensajeEstado().observe(this, resultadoTextView::setText);

        // Configurar botón de historial (optimizado)
        Button historialButton = findViewById(R.id.historialButton);
        historialButton.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, HistorialActivity.class)));
    }

    private void setupNacionalidadSpinner() {
        String[] paises = new String[]{"Seleccione país", "Guatemala", "Estados Unidos"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, paises);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        nacionalidadSpinner.setAdapter(adapter);
    }

    private void setupMetodoSpinner() {
        String[] metodos = new String[]{
                "Seleccione método",
                "Huella Dactilar",
                "Escáner de Pasaporte",
                "Reconocimiento Facial",
                "Escaneo de Iris"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, metodos);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        metodoSpinner.setAdapter(adapter);

        metodoSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (isInitialSelection) {
                    isInitialSelection = false;
                    return;
                }

                if (position == 0) {
                    return; // No hacer nada si selecciona "Seleccione método"
                }

                String metodoSeleccionado = metodos[position];
                iniciarAutenticacion(metodoSeleccionado);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void iniciarAutenticacion(String metodo) {
        String nombre = nombreEditText.getText().toString().trim();
        String nacionalidad = nacionalidadSpinner.getSelectedItemPosition() > 0 ?
                nacionalidadSpinner.getSelectedItem().toString() : null;

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese su nombre", Toast.LENGTH_SHORT).show();
            return;
        }

        if (nacionalidad == null) {
            Toast.makeText(this, "Por favor seleccione su nacionalidad", Toast.LENGTH_SHORT).show();
            return;
        }

        // Iniciar proceso de autenticación usando el ViewModel
        authViewModel.realizarAutenticacion(nombre, nacionalidad, metodo);

        // Resetear el spinner de método después de iniciar la autenticación
        metodoSpinner.setSelection(0);
    }
}