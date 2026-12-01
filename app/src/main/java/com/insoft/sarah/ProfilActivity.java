package com.insoft.sarah;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.insoft.sarah.json.ProfilRequestJson;
import com.insoft.sarah.json.ProfilResponseJson;
import com.insoft.sarah.model.Profil;



import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfilActivity extends AppCompatActivity {

    private TextView txtNamaGuru, txtIdGuru, txtKodeGuru,
            txtUsername, txtMonitoring, txtUpahTetap,
            txtPotonganTidakHadir, txtPotonganIzin,
            txtPotonganSakit;

    private ProgressBar progressProfil;

    private RegisterAPI registerAPI;

    private SessionManager sessionManager;

    private int idGuru;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        initView();

        ImageView btnKembali = findViewById(R.id.btnKembali);
        btnKembali.setOnClickListener(v -> finish());

        sessionManager = new SessionManager(this);

        HashMap<String, String> user = sessionManager.getSessionData();

        try {
            idGuru = Integer.parseInt(user.get(sessionManager.ID));
        } catch (Exception e) {
            Toast.makeText(this, "ID Guru tidak ditemukan.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        registerAPI = UtilsAPI.getApiService();

        getProfil();
    }

    private void initView() {
        txtNamaGuru = findViewById(R.id.txtNamaGuru);
        txtIdGuru = findViewById(R.id.txtIdGuru);
        txtKodeGuru = findViewById(R.id.txtKodeGuru);
        txtUsername = findViewById(R.id.txtUsername);
        txtMonitoring = findViewById(R.id.txtMonitoring);
        txtUpahTetap = findViewById(R.id.txtUpahTetap);
        txtPotonganTidakHadir = findViewById(R.id.txtPotonganTidakHadir);
        txtPotonganIzin = findViewById(R.id.txtPotonganIzin);
        txtPotonganSakit = findViewById(R.id.txtPotonganSakit);

        progressProfil = findViewById(R.id.progressProfil);
    }

    private void getProfil() {

        progressProfil.setVisibility(View.VISIBLE);

        ProfilRequestJson request = new ProfilRequestJson();
        request.setId_guru(idGuru);

        registerAPI.profil(request).enqueue(new Callback<ProfilResponseJson>() {
            @Override
            public void onResponse(
                    Call<ProfilResponseJson> call,
                    Response<ProfilResponseJson> response) {

                progressProfil.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {

                    ProfilResponseJson result = response.body();

                    if ("1".equals(result.getStatus()) && result.getData() != null) {
                        tampilkanProfil(result.getData());
                    } else {
                        Toast.makeText(
                                ProfilActivity.this,
                                result.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }

                } else {
                    Toast.makeText(
                            ProfilActivity.this,
                            "Gagal mengambil data profil.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(Call<ProfilResponseJson> call, Throwable t) {
                progressProfil.setVisibility(View.GONE);

                Toast.makeText(
                        ProfilActivity.this,
                        "Koneksi gagal: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void tampilkanProfil(Profil profil) {

        txtNamaGuru.setText(profil.getGuru());
        txtIdGuru.setText(profil.getId());
        txtKodeGuru.setText(profil.getKode());
        txtUsername.setText(profil.getUsername());

        String monitoring = "1".equals(profil.getMonitoring())
                ? "Aktif"
                : "Tidak Aktif";

        txtMonitoring.setText(monitoring);

        txtUpahTetap.setText(formatRupiah(profil.getUpah_tetap()));
        txtPotonganTidakHadir.setText(formatRupiah(profil.getPotongan_tidak_hadir()));
        txtPotonganIzin.setText(formatRupiah(profil.getPotongan_izin()));
        txtPotonganSakit.setText(formatRupiah(profil.getPotongan_sakit()));
    }

    private String formatRupiah(String nominal) {
        try {
            long angka = Long.parseLong(nominal);
            NumberFormat format = NumberFormat.getNumberInstance(
                    new Locale("id", "ID")
            );

            return "Rp " + format.format(angka);
        } catch (Exception e) {
            return "Rp 0";
        }
    }
}