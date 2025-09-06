package com.example.autenticacion_biometrica.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "autenticaciones")
public class AuthEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nombreCompleto;
    private String nacionalidad;
    private String metodoAutenticacion;
    private long tiempoMs;
    private long timestamp;

    public AuthEntity(String nombreCompleto, String nacionalidad, String metodoAutenticacion, long tiempoMs) {
        this.nombreCompleto = nombreCompleto;
        this.nacionalidad = nacionalidad;
        this.metodoAutenticacion = metodoAutenticacion;
        this.tiempoMs = tiempoMs;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getMetodoAutenticacion() {
        return metodoAutenticacion;
    }

    public void setMetodoAutenticacion(String metodoAutenticacion) {
        this.metodoAutenticacion = metodoAutenticacion;
    }

    public long getTiempoMs() {
        return tiempoMs;
    }

    public void setTiempoMs(long tiempoMs) {
        this.tiempoMs = tiempoMs;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
