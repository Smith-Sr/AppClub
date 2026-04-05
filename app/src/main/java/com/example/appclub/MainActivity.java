package com.example.appclub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnVisitante, btnClient, btnAdministrador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnVisitante     = findViewById(R.id.btnVisitante);
        btnClient        = findViewById(R.id.btnClient);
        btnAdministrador = findViewById(R.id.btnAdministrador);

        btnVisitante.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class))
        );

        btnClient.setOnClickListener(v ->
                Toast.makeText(this, "Próximamente", Toast.LENGTH_SHORT).show()
        );

        btnAdministrador.setOnClickListener(v ->
                startActivity(new Intent(this, AdminLoginActivity.class))
        );
    }
}