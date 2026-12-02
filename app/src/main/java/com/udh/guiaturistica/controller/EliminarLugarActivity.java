package com.udh.guiaturistica.controller;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.udh.guiaturistica.R;
import com.udh.guiaturistica.datos.RepositorioLugares;
import com.udh.guiaturistica.modelo.LugarItem;

import java.util.List;

public class EliminarLugarActivity extends AppCompatActivity {

    private RecyclerView rvEliminar;
    private List<LugarItem> listaLugares;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eliminar_lugar);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        rvEliminar = findViewById(R.id.rvEliminar);
        rvLugaresManager();

        cargarLista();
    }

    private void rvLugaresManager() {
        rvEliminar.setLayoutManager(new LinearLayoutManager(this));
    }

    private void cargarLista() {
        listaLugares = RepositorioLugares.getListaLugares();
        if (listaLugares.isEmpty()) {
            Toast.makeText(this, "No hay lugares para eliminar", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        EliminarAdapter adapter = new EliminarAdapter(listaLugares);
        rvEliminar.setAdapter(adapter);
    }

    private void confirmarEliminacion(int posicion, LugarItem lugar) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Deseas eliminar permanentemente el lugar '" + lugar.getNombre() + "'?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    RepositorioLugares.eliminarLugar(posicion);
                    Toast.makeText(EliminarLugarActivity.this, "¡Lugar eliminado con éxito!", Toast.LENGTH_SHORT).show();
                    cargarLista();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private class EliminarAdapter extends RecyclerView.Adapter<EliminarAdapter.ViewHolder> {
        private List<LugarItem> items;

        public EliminarAdapter(List<LugarItem> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lugar_eliminar, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            LugarItem lugar = items.get(position);
            holder.tvNombre.setText(lugar.getNombre());
            holder.tvTipo.setText("Categoría: " + lugar.getTipo());

            if (lugar.getImagenUri() != null && !lugar.getImagenUri().isEmpty()) {
                holder.ivFoto.setImageURI(Uri.parse(lugar.getImagenUri()));
            } else {
                holder.ivFoto.setImageResource(lugar.getImagenResId());
            }

            holder.btnEliminar.setOnClickListener(v -> confirmarEliminacion(position, lugar));
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivFoto;
            TextView tvNombre;
            TextView tvTipo;
            Button btnEliminar;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                ivFoto = itemView.findViewById(R.id.ivEliminarFoto);
                tvNombre = itemView.findViewById(R.id.tvEliminarNombre);
                tvTipo = itemView.findViewById(R.id.tvEliminarTipo);
                btnEliminar = itemView.findViewById(R.id.btnEliminar);
            }
        }
    }
}
