package com.udh.guiaturistica.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.udh.guiaturistica.R;
import com.udh.guiaturistica.datos.RepositorioLugares;
import com.udh.guiaturistica.modelo.LugarItem;

public class AgregarLugarActivity extends AppCompatActivity {

    private EditText etNombre, etApertura, etCierre, etDescripcion;
    private Spinner spTipo;
    private CheckBox cb24Horas;
    private ImageView ivFotoPreview;
    private String uriFoto = "";

    private final ActivityResultLauncher<String[]> selectorFoto =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null) {
                    try {
                        getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } catch (SecurityException ignored) {
                    }
                    uriFoto = uri.toString();
                    ivFotoPreview.setImageURI(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_lugar);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        etNombre = findViewById(R.id.etAgregarNombre);
        etApertura = findViewById(R.id.etAgregarApertura);
        etCierre = findViewById(R.id.etAgregarCierre);
        etDescripcion = findViewById(R.id.etAgregarDescripcion);
        spTipo = findViewById(R.id.spAgregarTipo);
        cb24Horas = findViewById(R.id.cbAgregar24Horas);
        ivFotoPreview = findViewById(R.id.ivAgregarFotoPreview);

        Button btnAgregarFoto = findViewById(R.id.btnAgregarFoto);
        Button btnGuardarLugar = findViewById(R.id.btnGuardarLugar);

        String[] tipos = {"Turístico", "Gastronómico", "Cultural"};
        ArrayAdapter<String> adapterTipo = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tipos);
        spTipo.setAdapter(adapterTipo);

        btnAgregarFoto.setOnClickListener(v -> selectorFoto.launch(new String[]{"image/*"}));
        btnGuardarLugar.setOnClickListener(v -> guardar());
    }

    private void guardar() {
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

        LugarItem nuevoLugar = new LugarItem(
                nombre, desc, tipo, apertura, cierre, es24, R.drawable.kotosh, uriFoto
        );

        RepositorioLugares.agregarLugar(nuevoLugar);
        Toast.makeText(this, "¡Lugar agregado con éxito!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
