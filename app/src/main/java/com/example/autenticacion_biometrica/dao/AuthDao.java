package com.example.autenticacion_biometrica.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.autenticacion_biometrica.model.AuthEntity;

import java.util.List;

@Dao
public interface AuthDao {
    @Insert
    void insert(AuthEntity auth);

    @Query("SELECT * FROM autenticaciones ORDER BY timestamp DESC")
    LiveData<List<AuthEntity>> getAllAuths();

    @Query("SELECT AVG(tiempoMs) FROM autenticaciones WHERE metodoAutenticacion = :metodo")
    LiveData<Double> getPromedioTiempoPorMetodo(String metodo);

    @Query("SELECT AVG(tiempoMs) FROM autenticaciones WHERE nacionalidad = :nacionalidad")
    LiveData<Double> getPromedioTiempoPorNacionalidad(String nacionalidad);
}
