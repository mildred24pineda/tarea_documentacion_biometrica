package com.example.autenticacion_biometrica.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.autenticacion_biometrica.dao.AuthDao;
import com.example.autenticacion_biometrica.database.AuthDatabase;
import com.example.autenticacion_biometrica.model.AuthEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AuthRepository {
    private AuthDao authDao;
    private LiveData<List<AuthEntity>> allAuths;
    private ExecutorService executorService;

    public AuthRepository(Application application) {
        AuthDatabase database = AuthDatabase.getInstance(application);
        authDao = database.authDao();
        allAuths = authDao.getAllAuths();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void insert(AuthEntity auth) {
        executorService.execute(() -> authDao.insert(auth));
    }

    public LiveData<List<AuthEntity>> getAllAuths() {
        return allAuths;
    }

    public LiveData<Double> getPromedioTiempoPorMetodo(String metodo) {
        return authDao.getPromedioTiempoPorMetodo(metodo);
    }

    public LiveData<Double> getPromedioTiempoPorNacionalidad(String nacionalidad) {
        return authDao.getPromedioTiempoPorNacionalidad(nacionalidad);
    }
}
