package com.udh.guiaturistica.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.udh.guiaturistica.R;
import com.udh.guiaturistica.adapter.LugarAdapter;
import com.udh.guiaturistica.datos.RepositorioLugares;
import com.udh.guiaturistica.modelo.LugarItem;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.List;

public class LugaresActivity extends AppCompatActivity {

    private List<LugarItem> listaCompleta = new ArrayList<>();
    private RecyclerView rvLugares;
    private SearchView svBuscar;
    private Spinner spFiltroTipo;
    private Spinner spFiltroHorario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lugares);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        svBuscar = findViewById(R.id.svBuscar);
        spFiltroTipo = findViewById(R.id.spFiltroTipo);
        spFiltroHorario = findViewById(R.id.spFiltroHorario);
        rvLugares = findViewById(R.id.rvLugares);
        rvLugares.setLayoutManager(new LinearLayoutManager(this));

        String[] opcionesTipo = {"Todos los tipos", "Turístico", "Gastronómico", "Cultural"};
        ArrayAdapter<String> adapterTipo = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, opcionesTipo);
        spFiltroTipo.setAdapter(adapterTipo);

        String[] opcionesHorario = {"Todos los horarios", "Abierto en este momento", "Abierto todo el tiempo (24h)"};
        ArrayAdapter<String> adapterHorario = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, opcionesHorario);
        spFiltroHorario.setAdapter(adapterHorario);

        svBuscar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filtrarLugares();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filtrarLugares();
                return true;
            }
        });

        AdapterView.OnItemSelectedListener spinnerListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filtrarLugares();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };

        spFiltroTipo.setOnItemSelectedListener(spinnerListener);
        spFiltroHorario.setOnItemSelectedListener(spinnerListener);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLugares();
        filtrarLugares();
    }

    private void cargarLugares() {
        listaCompleta.clear();
        listaCompleta.addAll(RepositorioLugares.getListaLugares());
    }

    private void filtrarLugares() {
        String textoBusqueda = svBuscar.getQuery() != null ? svBuscar.getQuery().toString().toLowerCase().trim() : "";
        String filtroTipo = spFiltroTipo.getSelectedItem() != null ? spFiltroTipo.getSelectedItem().toString() : "Todos los tipos";
        String filtroHorario = spFiltroHorario.getSelectedItem() != null ? spFiltroHorario.getSelectedItem().toString() : "Todos los horarios";

        int horaActual = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);

        List<LugarItem> filtrados = new ArrayList<>();
        for (LugarItem lugar : listaCompleta) {
            boolean coincideNombre = lugar.getNombre().toLowerCase().contains(textoBusqueda);

            boolean coincideTipo = filtroTipo.equalsIgnoreCase("Todos los tipos") ||
                    lugar.getTipo().equalsIgnoreCase(filtroTipo);

            boolean coincideHorario = true;
            if (filtroHorario.equalsIgnoreCase("Abierto en este momento")) {
                coincideHorario = lugar.estaAbiertoAhora(horaActual);
            } else if (filtroHorario.contains("24h")) {
                coincideHorario = lugar.isEs24Horas();
            }

            if (coincideNombre && coincideTipo && coincideHorario) {
                filtrados.add(lugar);
            }
        }

        filtrados.sort(Comparator.comparing(LugarItem::getNombre));
        LugarAdapter adapter = new LugarAdapter(filtrados);
        rvLugares.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_catalogo, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuAgregarLugar) {
            agregarLugar();
            return true;
        }
        if (id == R.id.menuEditarLugar) {
            editarLugar();
            return true;
        }
        if (id == R.id.menuEliminarLugar) {
            eliminarLugar();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void agregarLugar() {
        startActivity(new Intent(this, AgregarLugarActivity.class));
    }

    private void editarLugar() {
        startActivity(new Intent(this, EditarLugarActivity.class));
    }

    private void eliminarLugar() {
        if (listaCompleta.isEmpty()) {
            Toast.makeText(this, "No hay lugares para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] nombres = new String[listaCompleta.size()];
        for (int i = 0; i < listaCompleta.size(); i++) {
            nombres[i] = listaCompleta.get(i).getNombre();
        }

        new AlertDialog.Builder(this)
                .setTitle("Selecciona el lugar a eliminar")
                .setItems(nombres, (dialog, which) -> {
                    LugarItem seleccionado = listaCompleta.get(which);
                    int posicionReal = RepositorioLugares.getListaLugares().indexOf(seleccionado);

                    new AlertDialog.Builder(LugaresActivity.this)
                            .setTitle("Confirmar eliminación")
                            .setMessage("¿Deseas eliminar '" + seleccionado.getNombre() + "'?")
                            .setPositiveButton("Eliminar", (dialogConfirm, whichConfirm) -> {
                                if (posicionReal != -1) {
                                    RepositorioLugares.eliminarLugar(posicionReal);
                                    Toast.makeText(LugaresActivity.this, "Lugar eliminado", Toast.LENGTH_SHORT).show();
                                    cargarLugares();
                                    filtrarLugares();
                                }
                            })
                            .setNegativeButton("Cancelar", null)
                            .show();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
