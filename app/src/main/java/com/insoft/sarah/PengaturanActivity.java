package com.insoft.sarah;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PengaturanActivity extends AppCompatActivity {

    private TextView btnKembali;
    private LinearLayout btnUbahPassword, btnProfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pengaturan);

        btnKembali = findViewById(R.id.btnKembali);
        btnUbahPassword = findViewById(R.id.btnUbahPassword);
        btnProfil = findViewById(R.id.btnProfil);

        btnKembali.setOnClickListener(v -> finish());

        btnUbahPassword.setOnClickListener(v -> {
            // Navigasi ke halaman Ubah Password
            Intent intent = new Intent(PengaturanActivity.this, UbahPasswordActivity.class);
            startActivity(intent);
        });

        btnProfil.setOnClickListener(v -> {
            // Navigasi ke halaman Profil
            Intent intent = new Intent(PengaturanActivity.this, ProfilActivity.class);
            startActivity(intent);
        });
    }
}
