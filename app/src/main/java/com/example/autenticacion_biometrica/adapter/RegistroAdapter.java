package com.example.autenticacion_biometrica.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.autenticacion_biometrica.R;
import com.example.autenticacion_biometrica.model.AuthEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RegistroAdapter extends RecyclerView.Adapter<RegistroAdapter.RegistroViewHolder> {
    private List<AuthEntity> registros = new ArrayList<>();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault());

    @NonNull
    @Override
    public RegistroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);
        return new RegistroViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull RegistroViewHolder holder, int position) {
        AuthEntity registro = registros.get(position);
        holder.nombreTextView.setText(registro.getNombreCompleto());
        holder.detallesTextView.setText(String.format("Nacionalidad: %s | Método: %s",
                registro.getNacionalidad(), registro.getMetodoAutenticacion()));
        holder.tiempoTextView.setText(String.format("Tiempo: %d ms", registro.getTiempoMs()));
        holder.fechaTextView.setText(dateFormat.format(new Date(registro.getTimestamp())));
    }

    @Override
    public int getItemCount() {
        return registros.size();
    }

    public void setRegistros(List<AuthEntity> registros) {
        this.registros = registros;
        notifyDataSetChanged();
    }

    static class RegistroViewHolder extends RecyclerView.ViewHolder {
        private TextView nombreTextView;
        private TextView detallesTextView;
        private TextView tiempoTextView;
        private TextView fechaTextView;

        public RegistroViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreTextView = itemView.findViewById(R.id.nombreTextView);
            detallesTextView = itemView.findViewById(R.id.detallesTextView);
            tiempoTextView = itemView.findViewById(R.id.tiempoTextView);
            fechaTextView = itemView.findViewById(R.id.fechaTextView);
        }
    }
}
