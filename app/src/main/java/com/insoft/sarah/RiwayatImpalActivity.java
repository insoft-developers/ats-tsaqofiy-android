package com.insoft.sarah;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.adapter.RiwayatImpalAdapter;
import com.insoft.sarah.json.RiwayatImpalRequestJson;
import com.insoft.sarah.json.RiwayatImpalResponseJson;
import com.insoft.sarah.model.RiwayatImpal;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

// Sesuaikan import ApiInterface, ApiClient, dan SessionManager
// dengan package yang digunakan di project Anda.

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RiwayatImpalActivity extends AppCompatActivity {

    private TextView btnKembali, txtJumlah, txtKosong;
    private Spinner spinnerBulan, spinnerTahun;
    private RecyclerView recyclerRiwayatImpal;
    private ProgressBar progressBar;
    private LinearLayout layoutKosong;

    private RiwayatImpalAdapter adapter;
    private final List<RiwayatImpal> daftarImpal = new ArrayList<>();

    private int idGuru;
    private boolean filterSiap = false;

    private final String[] namaBulan = {
            "Januari", "Februari", "Maret", "April",
            "Mei", "Juni", "Juli", "Agustus",
            "September", "Oktober", "November", "Desember"
    };

    private RegisterAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat_impal);

        btnKembali = findViewById(R.id.btnKembali);
        txtJumlah = findViewById(R.id.txtJumlah);
        txtKosong = findViewById(R.id.txtKosong);

        spinnerBulan = findViewById(R.id.spinnerBulan);
        spinnerTahun = findViewById(R.id.spinnerTahun);

        recyclerRiwayatImpal = findViewById(R.id.recyclerRiwayatImpal);
        progressBar = findViewById(R.id.progressBar);
        layoutKosong = findViewById(R.id.layoutKosong);

        btnKembali.setOnClickListener(v -> finish());

        // Ambil ID guru dari session
        SessionManager sessionManager = new SessionManager(this);
        HashMap<String, String> user = sessionManager.getSessionData();

        String idGuruString = user.get(sessionManager.ID);

        if (idGuruString == null || idGuruString.isEmpty()) {
            Toast.makeText(this, "ID guru tidak ditemukan.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        idGuru = Integer.parseInt(idGuruString);

        recyclerRiwayatImpal.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new RiwayatImpalAdapter(daftarImpal);
        recyclerRiwayatImpal.setAdapter(adapter);

        setupFilter();
    }

    private void setupFilter() {

        Calendar calendar = Calendar.getInstance();

        int bulanSekarang = calendar.get(Calendar.MONTH);
        int tahunSekarang = calendar.get(Calendar.YEAR);

        ArrayAdapter<String> adapterBulan = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                namaBulan
        );

        adapterBulan.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerBulan.setAdapter(adapterBulan);
        spinnerBulan.setSelection(bulanSekarang);

        List<String> daftarTahun = new ArrayList<>();

        for (int tahun = tahunSekarang; tahun >= tahunSekarang - 5; tahun--) {
            daftarTahun.add(String.valueOf(tahun));
        }

        ArrayAdapter<String> adapterTahun = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                daftarTahun
        );

        adapterTahun.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerTahun.setAdapter(adapterTahun);
        spinnerTahun.setSelection(0);

        AdapterView.OnItemSelectedListener listener =
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        if (filterSiap) {
                            loadRiwayatImpal();
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                };

        spinnerBulan.setOnItemSelectedListener(listener);
        spinnerTahun.setOnItemSelectedListener(listener);

        spinnerBulan.post(() -> {
            filterSiap = true;
            loadRiwayatImpal();
        });
    }

    private void loadRiwayatImpal() {

        int bulan = spinnerBulan.getSelectedItemPosition() + 1;

        int tahun = Integer.parseInt(
                spinnerTahun.getSelectedItem().toString()
        );

        progressBar.setVisibility(View.VISIBLE);
        recyclerRiwayatImpal.setVisibility(View.GONE);
        layoutKosong.setVisibility(View.GONE);

        RiwayatImpalRequestJson request =
                new RiwayatImpalRequestJson();

        request.setId_guru(idGuru);
        request.setBulan(bulan);
        request.setTahun(tahun);

        // Gunakan inisialisasi Retrofit yang sama dengan project Anda.
        api = UtilsAPI.getApiService();

        api.riwayat_impal(request).enqueue(
                new Callback<RiwayatImpalResponseJson>() {

                    @Override
                    public void onResponse(
                            Call<RiwayatImpalResponseJson> call,
                            Response<RiwayatImpalResponseJson> response) {

                        progressBar.setVisibility(View.GONE);

                        if (response.isSuccessful() && response.body() != null) {

                            RiwayatImpalResponseJson result = response.body();

                            if (Boolean.TRUE.equals(result.getSuccess())) {

                                daftarImpal.clear();

                                if (result.getData() != null) {
                                    daftarImpal.addAll(result.getData());
                                }

                                adapter.notifyDataSetChanged();

                                txtJumlah.setText(
                                        "Riwayat Impal (" + daftarImpal.size() + ")"
                                );

                                if (daftarImpal.isEmpty()) {
                                    recyclerRiwayatImpal.setVisibility(View.GONE);
                                    layoutKosong.setVisibility(View.VISIBLE);
                                    txtKosong.setText(
                                            "Tidak ada riwayat impal pada periode ini."
                                    );
                                } else {
                                    layoutKosong.setVisibility(View.GONE);
                                    recyclerRiwayatImpal.setVisibility(View.VISIBLE);
                                }

                            } else {
                                tampilkanKosong(result.getMessage());
                            }

                        } else {
                            tampilkanKosong(
                                    "Gagal mengambil data riwayat impal."
                            );
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<RiwayatImpalResponseJson> call,
                            Throwable t) {

                        progressBar.setVisibility(View.GONE);
                        tampilkanKosong("Koneksi gagal: " + t.getMessage());
                    }
                });
    }

    private void tampilkanKosong(String pesan) {

        daftarImpal.clear();
        adapter.notifyDataSetChanged();

        txtJumlah.setText("Riwayat Impal (0)");
        txtKosong.setText(
                pesan == null ? "Tidak ada data riwayat impal." : pesan
        );

        recyclerRiwayatImpal.setVisibility(View.GONE);
        layoutKosong.setVisibility(View.VISIBLE);
    }
}
