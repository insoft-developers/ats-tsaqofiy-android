package com.insoft.sarah;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RiwayatActivity extends AppCompatActivity {

    TextView btnKembali;
    LinearLayout btnRiwayatAbsensi;
    LinearLayout btnRiwayatImpal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);

        btnKembali = findViewById(R.id.btnKembali);
        btnRiwayatAbsensi = findViewById(R.id.btnRiwayatAbsensi);
        btnRiwayatImpal = findViewById(R.id.btnRiwayatImpal);

        btnKembali.setOnClickListener(v -> finish());

        btnRiwayatAbsensi.setOnClickListener(v -> {
            // Halaman riwayat absensi akan dibuat berikutnya
            Intent intent = new Intent(RiwayatActivity.this, RiwayatAbsensiActivity.class);
            startActivity(intent);
        });

        btnRiwayatImpal.setOnClickListener(v -> {
            // Halaman riwayat impal akan dibuat berikutnya
            Intent intent = new Intent(RiwayatActivity.this, RiwayatImpalActivity.class);
            startActivity(intent);
        });
    }
}