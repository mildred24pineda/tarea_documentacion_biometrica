package com.example.autenticacion_biometrica.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.autenticacion_biometrica.dao.AuthDao;
import com.example.autenticacion_biometrica.model.AuthEntity;

@Database(entities = {AuthEntity.class}, version = 1, exportSchema = false)
public abstract class AuthDatabase extends RoomDatabase {
    private static AuthDatabase instance;
    public abstract AuthDao authDao();

    public static synchronized AuthDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AuthDatabase.class,
                    "auth_database"
            ).build();
        }
        return instance;
    }
}
