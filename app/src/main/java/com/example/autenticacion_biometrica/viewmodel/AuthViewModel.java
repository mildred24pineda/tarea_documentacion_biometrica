package com.example.autenticacion_biometrica.viewmodel;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.autenticacion_biometrica.model.AuthEntity;
import com.example.autenticacion_biometrica.repository.AuthRepository;

import java.util.List;
import java.util.Random;

public class AuthViewModel extends AndroidViewModel {
    private AuthRepository repository;
    private LiveData<List<AuthEntity>> allAuths;
    private MutableLiveData<String> mensajeEstado = new MutableLiveData<>();
    private Random random = new Random();
    private Handler handler = new Handler(Looper.getMainLooper());

    public AuthViewModel(Application application) {
        super(application);
        repository = new AuthRepository(application);
        allAuths = repository.getAllAuths();
    }

    public void realizarAutenticacion(String nombreCompleto, String nacionalidad, String metodoAutenticacion) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            mensajeEstado.setValue("Error: El nombre completo es requerido");
            return;
        }
        if (nacionalidad == null || nacionalidad.trim().isEmpty()) {
            mensajeEstado.setValue("Error: Debe seleccionar una nacionalidad");
            return;
        }

        mensajeEstado.setValue("Procesando autenticación...");

        // Simular el tiempo de procesamiento (entre 500ms y 2000ms)
        long startTime = System.currentTimeMillis();
        handler.postDelayed(() -> {
            long tiempoProcesamiento = System.currentTimeMillis() - startTime;

            AuthEntity auth = new AuthEntity(nombreCompleto, nacionalidad, metodoAutenticacion, tiempoProcesamiento);
            repository.insert(auth);

            mensajeEstado.setValue(String.format("Autenticación exitosa mediante %s. Tiempo: %d ms",
                    metodoAutenticacion, tiempoProcesamiento));
        }, 500 + random.nextInt(1500));
    }

    public LiveData<List<AuthEntity>> getAllAuths() {
        return allAuths;
    }

    public LiveData<String> getMensajeEstado() {
        return mensajeEstado;
    }

    public LiveData<Double> getPromedioTiempoPorMetodo(String metodo) {
        return repository.getPromedioTiempoPorMetodo(metodo);
    }

    public LiveData<Double> getPromedioTiempoPorNacionalidad(String nacionalidad) {
        return repository.getPromedioTiempoPorNacionalidad(nacionalidad);
    }
}
