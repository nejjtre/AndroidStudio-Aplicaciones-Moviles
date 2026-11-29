package com.udh.guiaturistica.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.udh.guiaturistica.R;
import com.udh.guiaturistica.datos.RepositorioLugares;
import com.udh.guiaturistica.modelo.LugarItem;

import java.util.ArrayList;
import java.util.List;

public class EditarLugarActivity extends AppCompatActivity {

    private Spinner spSeleccionarLugar, spTipo;
    private EditText etNombre, etApertura, etCierre, etDescripcion;
    private CheckBox cb24Horas;

    private List<LugarItem> listaLugares = new ArrayList<>();
    private ArrayAdapter<String> adapterTipos;
    private int posicionSeleccionada = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_lugar);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        spSeleccionarLugar = findViewById(R.id.spSeleccionarLugar);
        spTipo = findViewById(R.id.spEditarTipo);
        etNombre = findViewById(R.id.etEditarNombre);
        etApertura = findViewById(R.id.etEditarApertura);
        etCierre = findViewById(R.id.etEditarCierre);
        etDescripcion = findViewById(R.id.etEditarDescripcion);
        cb24Horas = findViewById(R.id.cbEditar24Horas);
        Button btnGuardarCambios = findViewById(R.id.btnGuardarCambios);

        String[] tipos = {"Turístico", "Gastronómico", "Cultural"};
        adapterTipos = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tipos);
        spTipo.setAdapter(adapterTipos);

        cargarLugaresEnSpinner();

        spSeleccionarLugar.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                posicionSeleccionada = position;
                cargarDatosLugar(listaLugares.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnGuardarCambios.setOnClickListener(v -> guardarCambios());
    }

    private void cargarLugaresEnSpinner() {
        listaLugares = RepositorioLugares.getListaLugares();
        if (listaLugares.isEmpty()) {
            Toast.makeText(this, "No hay lugares para editar", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        List<String> nombres = new ArrayList<>();
        for (LugarItem lugar : listaLugares) {
            nombres.add(lugar.getNombre());
        }

        ArrayAdapter<String> adapterNombres = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, nombres);
        spSeleccionarLugar.setAdapter(adapterNombres);
    }

    private void cargarDatosLugar(LugarItem lugar) {
        etNombre.setText(lugar.getNombre());
        etDescripcion.setText(lugar.getDescripcion());
        etApertura.setText(String.valueOf(lugar.getHoraApertura()));
        etCierre.setText(String.valueOf(lugar.getHoraCierre()));
        cb24Horas.setChecked(lugar.isEs24Horas());

        int posTipo = adapterTipos.getPosition(lugar.getTipo());
        if (posTipo >= 0) {
            spTipo.setSelection(posTipo);
        }
    }

    private void guardarCambios() {
        if (posicionSeleccionada == -1) return;

        String nombre = etNombre.getText().toString().trim();
        String desc = etDescripcion.getText().toString().trim();
        String tipo = spTipo.getSelectedItem().toString();
        String txtApertura = etApertura.getText().toString().trim();
        String txtCierre = etCierre.getText().toString().trim();
        boolean es24 = cb24Horas.isChecked();

        if (nombre.isEmpty() || desc.isEmpty()) {
            Toast.makeText(this, "Por favor completa el nombre y la descripción", Toast.LENGTH_SHORT).show();
            return;
        }

        int apertura = txtApertura.isEmpty() ? 8 : Integer.parseInt(txtApertura);
        int cierre = txtCierre.isEmpty() ? 18 : Integer.parseInt(txtCierre);

        LugarItem seleccionado = listaLugares.get(posicionSeleccionada);
        LugarItem actualizado = new LugarItem(
                nombre, desc, tipo, apertura, cierre, es24, seleccionado.getImagenResId(), seleccionado.getImagenUri()
        );

        RepositorioLugares.actualizarLugar(posicionSeleccionada, actualizado);
        Toast.makeText(this, "¡Lugar actualizado con éxito!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
