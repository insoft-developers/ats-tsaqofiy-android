package com.insoft.sarah;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.adapter.JadwalAbsensiAdapter;
import com.insoft.sarah.json.JadwalAbsenResponseJson;
import com.insoft.sarah.model.JadwalAbsensi;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JadwalAbsensiActivity extends AppCompatActivity {

    private RecyclerView recyclerJadwal;
    private ProgressBar progressJadwal;
    private TextView txtKosong, txtJumlahJadwal;

    private JadwalAbsensiAdapter adapter;
    private List<JadwalAbsensi> listJadwal = new ArrayList<>();

    private RegisterAPI registerAPI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_jadwal_absensi);

        registerAPI = UtilsAPI.getApiService();

        recyclerJadwal = findViewById(R.id.recyclerJadwal);
        progressJadwal = findViewById(R.id.progressJadwal);
        txtKosong = findViewById(R.id.txtKosong);
        txtJumlahJadwal = findViewById(R.id.txtJumlahJadwal);

        recyclerJadwal.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new JadwalAbsensiAdapter(
                listJadwal,
                jadwal -> pilihJadwal(jadwal)
        );

        recyclerJadwal.setAdapter(adapter);

        loadJadwal();
    }

    private void loadJadwal() {

        progressJadwal.setVisibility(View.VISIBLE);
        recyclerJadwal.setVisibility(View.GONE);
        txtKosong.setVisibility(View.GONE);

        registerAPI.listjadwal().enqueue(new Callback<JadwalAbsenResponseJson>() {

            @Override
            public void onResponse(
                    Call<JadwalAbsenResponseJson> call,
                    Response<JadwalAbsenResponseJson> response) {

                progressJadwal.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {

                    JadwalAbsenResponseJson result = response.body();

                    if ("1".equals(result.getStatus())) {

                        listJadwal.clear();

                        if (result.getData() != null) {

                            for (JadwalAbsensi jadwal : result.getData()) {
                                listJadwal.add(jadwal);
                            }
                        }

                        adapter.notifyDataSetChanged();

                        txtJumlahJadwal.setText(
                                listJadwal.size() + " Jadwal"
                        );

                        if (listJadwal.isEmpty()) {
                            txtKosong.setVisibility(View.VISIBLE);
                            recyclerJadwal.setVisibility(View.GONE);
                        } else {
                            recyclerJadwal.setVisibility(View.VISIBLE);
                            txtKosong.setVisibility(View.GONE);
                        }

                    } else {

                        txtKosong.setText("Gagal mengambil data jadwal.");
                        txtKosong.setVisibility(View.VISIBLE);
                    }

                } else {

                    txtKosong.setText("Server gagal merespons.");
                    txtKosong.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(
                    Call<JadwalAbsenResponseJson> call,
                    Throwable t) {

                progressJadwal.setVisibility(View.GONE);

                txtKosong.setText(
                        "Gagal terhubung ke server.\n" +
                                "Periksa koneksi internet Anda."
                );

                txtKosong.setVisibility(View.VISIBLE);

                Toast.makeText(
                        JadwalAbsensiActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void pilihJadwal(JadwalAbsensi jadwal) {
        Intent intent = new Intent(
                JadwalAbsensiActivity.this,
                CekinActivity.class
        );

        intent.putExtra("id_jadwal", jadwal.getId());
        intent.putExtra("nama_jadwal", jadwal.getNama_jadwal());

        startActivity(intent);
    }
}
