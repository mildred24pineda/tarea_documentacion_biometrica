package com.example.autenticacion_biometrica;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.autenticacion_biometrica.adapter.RegistroAdapter;
import com.example.autenticacion_biometrica.viewmodel.AuthViewModel;

public class HistorialActivity extends AppCompatActivity {
    private AuthViewModel authViewModel;
    private RegistroAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        // Configurar RecyclerView
        RecyclerView recyclerView = findViewById(R.id.historialRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new RegistroAdapter();
        recyclerView.setAdapter(adapter);

        // Configurar ViewModel y observar cambios
        authViewModel = new ViewModelProvider(this).get(AuthViewModel.class);
        authViewModel.getAllAuths().observe(this, registros -> {
            adapter.setRegistros(registros);
        });

        // Configurar botón de regreso
        Button regresarButton = findViewById(R.id.regresarButton);
        regresarButton.setOnClickListener(v -> finish());
    }
}
