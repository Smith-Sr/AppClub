package com.example.appclub;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class AdminPanelActivity extends AppCompatActivity {

    Button tabClientes, tabUsuarios, btnAgregar, btnCerrarSesion;
    EditText etBuscar;
    ListView listView;

    // Datos en memoria
    List<String> listaClientes = new ArrayList<>();
    List<String> listaUsuarios = new ArrayList<>();
    List<String> listaActual   = new ArrayList<>();
    List<String> listaFiltrada = new ArrayList<>();

    ArrayAdapter<String> adapter;
    boolean enClientes = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_panel);

        tabClientes      = findViewById(R.id.tabClientes);
        tabUsuarios      = findViewById(R.id.tabUsuarios);
        btnAgregar       = findViewById(R.id.btnAgregar);
        btnCerrarSesion  = findViewById(R.id.btnCerrarSesion);
        etBuscar         = findViewById(R.id.etBuscar);
        listView         = findViewById(R.id.listView);

        // Datos de ejemplo
        listaClientes.add("Carlos Pérez — DNI: 12345678");
        listaClientes.add("María López — DNI: 87654321");
        listaClientes.add("Juan Torres — DNI: 11223344");

        listaUsuarios.add("visitante01 — visitante@club.com");
        listaUsuarios.add("visitante02 — otro@club.com");

        // Mostrar clientes por defecto
        cargarLista(listaClientes);

        // Tabs
        tabClientes.setOnClickListener(v -> {
            enClientes = true;
            tabClientes.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(0xFF6A0DAD));
            tabClientes.setTextColor(0xFFFFFFFF);
            tabUsuarios.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(0xFFFFFFFF));
            tabUsuarios.setTextColor(0xFF6A0DAD);
            cargarLista(listaClientes);
            etBuscar.setText("");
        });

        tabUsuarios.setOnClickListener(v -> {
            enClientes = false;
            tabUsuarios.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(0xFF6A0DAD));
            tabUsuarios.setTextColor(0xFFFFFFFF);
            tabClientes.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(0xFFFFFFFF));
            tabClientes.setTextColor(0xFF6A0DAD);
            cargarLista(listaUsuarios);
            etBuscar.setText("");
        });

        // Buscar
        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int i, int i1, int i2) {}
            @Override public void onTextChanged(CharSequence s, int i, int i1, int i2) {
                filtrar(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Agregar
        btnAgregar.setOnClickListener(v -> mostrarDialogoAgregar());

        // Click en item — editar o eliminar
        listView.setOnItemClickListener((parent, view, position, id) ->
                mostrarDialogoOpciones(position)
        );

        // Cerrar sesión
        btnCerrarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    void cargarLista(List<String> lista) {
        listaActual = lista;
        listaFiltrada = new ArrayList<>(lista);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, listaFiltrada);
        listView.setAdapter(adapter);
    }

    void filtrar(String texto) {
        listaFiltrada.clear();
        if (texto.isEmpty()) {
            listaFiltrada.addAll(listaActual);
        } else {
            for (String item : listaActual) {
                if (item.toLowerCase().contains(texto.toLowerCase()))
                    listaFiltrada.add(item);
            }
        }
        adapter.notifyDataSetChanged();
    }

    void mostrarDialogoAgregar() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(enClientes ? "Agregar Cliente" : "Agregar Usuario");

        View view = LayoutInflater.from(this)
                .inflate(android.R.layout.simple_list_item_1, null);
        EditText input = new EditText(this);
        input.setHint(enClientes
                ? "Nombre — DNI: 00000000"
                : "nombre — email@club.com");
        input.setPadding(40, 20, 40, 20);
        builder.setView(input);

        builder.setPositiveButton("Guardar", (dialog, which) -> {
            String texto = input.getText().toString().trim();
            if (!texto.isEmpty()) {
                listaActual.add(texto);
                filtrar(etBuscar.getText().toString());
                Toast.makeText(this, "Agregado correctamente", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    void mostrarDialogoOpciones(int position) {
        String item = listaFiltrada.get(position);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(item);
        builder.setItems(new String[]{"Editar", "Eliminar"}, (dialog, which) -> {
            if (which == 0) {
                mostrarDialogoEditar(position, item);
            } else {
                listaActual.remove(item);
                filtrar(etBuscar.getText().toString());
                Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
            }
        });
        builder.show();
    }

    void mostrarDialogoEditar(int position, String itemActual) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Editar");

        EditText input = new EditText(this);
        input.setText(itemActual);
        input.setPadding(40, 20, 40, 20);
        builder.setView(input);

        builder.setPositiveButton("Guardar", (dialog, which) -> {
            String nuevo = input.getText().toString().trim();
            if (!nuevo.isEmpty()) {
                int idx = listaActual.indexOf(itemActual);
                if (idx >= 0) listaActual.set(idx, nuevo);
                filtrar(etBuscar.getText().toString());
                Toast.makeText(this, "Actualizado", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }
}