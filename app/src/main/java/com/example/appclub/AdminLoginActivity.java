package com.example.appclub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminLoginActivity extends AppCompatActivity {

    private static final String ADMIN_EMAIL = "admin@club.com";
    private static final String ADMIN_PASS  = "admin123";

    EditText etEmail, etPassword;
    Button btnLogin, btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        etEmail   = findViewById(R.id.etAdminEmail);
        etPassword = findViewById(R.id.etAdminPassword);
        btnLogin   = findViewById(R.id.btnAdminLogin);
        btnVolver  = findViewById(R.id.btnAdminVolver);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass  = etPassword.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (email.equals(ADMIN_EMAIL) && pass.equals(ADMIN_PASS)) {
                startActivity(new Intent(this, AdminPanelActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                etPassword.setText("");
            }
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}