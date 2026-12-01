
package com.insoft.sarah;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.adapter.PelajaranHariIniAdapter;
import com.insoft.sarah.json.ImpalSayaRequestJson;
import com.insoft.sarah.json.ImpalSayaResponseJson;
import com.insoft.sarah.model.DaftarPelajaran;

import java.util.ArrayList;
import java.util.HashMap;

import android.widget.FrameLayout;
import android.widget.Toast;

import com.insoft.sarah.adapter.ImpalAdapter;
import com.insoft.sarah.model.Impal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PelajaranHariIniActivity extends AppCompatActivity {

    private RecyclerView recyclerPelajaran;
    private TextView txtHariTanggal;
    private TextView txtNamaGuru;
    private TextView txtJumlahPelajaran;
    private LinearLayout txtKosong;

    private ArrayList<DaftarPelajaran> daftarPelajaran;
    private PelajaranHariIniAdapter adapter;
    private TextView tabDaftarPelajaran, tabImpalSaya;

    private LinearLayout layoutDaftarPelajaran;
    private LinearLayout layoutImpalSaya;
    private LinearLayout layoutImpalKosong;

    private RecyclerView recyclerImpalSaya;

    private ArrayList<Impal> daftarImpalSaya;
    private ImpalAdapter adapterImpalSaya;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pelajaran_hari_ini);

        // Inisialisasi komponen XML
        recyclerPelajaran = findViewById(R.id.recyclerPelajaran);
        txtHariTanggal = findViewById(R.id.txtHariTanggal);
        txtNamaGuru = findViewById(R.id.txtNamaGuru);
        txtJumlahPelajaran = findViewById(R.id.txtJumlahPelajaran);
        txtKosong = findViewById(R.id.txtKosong);

        tabDaftarPelajaran = findViewById(R.id.tabDaftarPelajaran);
        tabImpalSaya = findViewById(R.id.tabImpalSaya);

        layoutDaftarPelajaran = findViewById(R.id.layoutDaftarPelajaran);
        layoutImpalSaya = findViewById(R.id.layoutImpalSaya);

        recyclerImpalSaya = findViewById(R.id.recyclerImpalSaya);
        layoutImpalKosong = findViewById(R.id.layoutImpalKosong);

// RecyclerView impal
        daftarImpalSaya = new ArrayList<>();

        recyclerImpalSaya.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapterImpalSaya = new ImpalAdapter(
                this,
                daftarImpalSaya, false
        );

        recyclerImpalSaya.setAdapter(adapterImpalSaya);

// Klik tab
        tabDaftarPelajaran.setOnClickListener(v -> tampilkanTab(false));

        tabImpalSaya.setOnClickListener(v -> tampilkanTab(true));

// Default: Daftar Pelajaran
        tampilkanTab(false);

        // Ambil data dari MainActivity terlebih dahulu
        String hari = getIntent().getStringExtra("hari");
        String tanggal = getIntent().getStringExtra("tanggal");

        ArrayList<DaftarPelajaran> data =
                (ArrayList<DaftarPelajaran>) getIntent()
                        .getSerializableExtra("data_pelajaran");

        daftarPelajaran = data != null
                ? data
                : new ArrayList<>();

        // Tampilkan hari dan tanggal
        txtHariTanggal.setText(
                (hari != null ? hari : "") +
                        (tanggal != null ? " - " + tanggal : "")
        );

        // Tampilkan nama guru
        if (!daftarPelajaran.isEmpty()) {
            String namaGuru = daftarPelajaran.get(0).getNama_guru();

            txtNamaGuru.setText(
                    namaGuru != null ? namaGuru : "Daftar pelajaran"
            );
        } else {
            txtNamaGuru.setText("Daftar pelajaran");
        }

        // Tampilkan jumlah pelajaran
        txtJumlahPelajaran.setText(
                daftarPelajaran.size() + " Pelajaran Hari Ini"
        );

        // Atur RecyclerView
        recyclerPelajaran.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new PelajaranHariIniAdapter(daftarPelajaran);
        recyclerPelajaran.setAdapter(adapter);

        // Tampilkan daftar atau pesan kosong
        if (daftarPelajaran.isEmpty()) {
            recyclerPelajaran.setVisibility(View.GONE);
            txtKosong.setVisibility(View.VISIBLE);
        } else {
            recyclerPelajaran.setVisibility(View.VISIBLE);
            txtKosong.setVisibility(View.GONE);
        }
    }
    private void tampilkanTab(boolean impal) {

        layoutDaftarPelajaran.setVisibility(
                impal ? View.GONE : View.VISIBLE
        );

        layoutImpalSaya.setVisibility(
                impal ? View.VISIBLE : View.GONE
        );

        if (impal) {
            tabImpalSaya.setBackgroundResource(R.drawable.bg_tab_active);
            tabImpalSaya.setTextColor(Color.parseColor("#174D35"));

            tabDaftarPelajaran.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabDaftarPelajaran.setTextColor(Color.parseColor("#789087"));
            loadImpalSaya();

        } else {
            tabDaftarPelajaran.setBackgroundResource(R.drawable.bg_tab_active);
            tabDaftarPelajaran.setTextColor(Color.parseColor("#174D35"));

            tabImpalSaya.setBackgroundResource(R.drawable.bg_tab_inactive);
            tabImpalSaya.setTextColor(Color.parseColor("#789087"));
        }
    }


    private void loadImpalSaya() {

        SessionManager sessionManager = new SessionManager(this);

        HashMap<String, String> user = sessionManager.getSessionData();

        String idGuruString = user.get(sessionManager.ID);

        if (idGuruString == null || idGuruString.isEmpty()) {
            Toast.makeText(this, "ID guru tidak ditemukan",
                    Toast.LENGTH_LONG).show();
            return;
        }

        int idGuru = Integer.parseInt(idGuruString);

        ImpalSayaRequestJson request = new ImpalSayaRequestJson();
        request.setId_guru(idGuru);
        RegisterAPI api = UtilsAPI.getApiService();
        api.impal_saya(request).enqueue(new Callback<ImpalSayaResponseJson>() {
            @Override
            public void onResponse(
                    Call<ImpalSayaResponseJson> call,
                    Response<ImpalSayaResponseJson> response) {

                if (response.isSuccessful() && response.body() != null) {

                    ImpalSayaResponseJson result = response.body();

                    if (Boolean.TRUE.equals(result.getSuccess())
                            && result.getData() != null) {

                        daftarImpalSaya.clear();
                        daftarImpalSaya.addAll(result.getData());

                        adapterImpalSaya.notifyDataSetChanged();

                        boolean kosong = daftarImpalSaya.isEmpty();

                        recyclerImpalSaya.setVisibility(
                                kosong ? View.GONE : View.VISIBLE
                        );

                        layoutImpalKosong.setVisibility(
                                kosong ? View.VISIBLE : View.GONE
                        );

                    } else {
                        daftarImpalSaya.clear();
                        adapterImpalSaya.notifyDataSetChanged();

                        recyclerImpalSaya.setVisibility(View.GONE);
                        layoutImpalKosong.setVisibility(View.VISIBLE);
                    }

                } else {
                    Toast.makeText(PelajaranHariIniActivity.this,
                            "Gagal mengambil data impal saya",
                            Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(
                    Call<ImpalSayaResponseJson> call,
                    Throwable t) {

                Toast.makeText(PelajaranHariIniActivity.this,
                        "Koneksi gagal: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

}
