
package com.insoft.sarah;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.insoft.sarah.json.UbahPasswordRequestJson;
import com.insoft.sarah.json.UbahPasswordResponseJson;

// Sesuaikan package import RegisterAPI dan UtilsAPI
// dengan lokasi class Retrofit di project Anda.

import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UbahPasswordActivity extends AppCompatActivity {

    private TextView btnKembali;

    private EditText edtPasswordLama;
    private EditText edtPasswordBaru;
    private EditText edtKonfirmasiPassword;

    private Button btnSimpanPassword;

    private String usernameGuru;

    private RegisterAPI api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubah_password);

        btnKembali = findViewById(R.id.btnKembali);

        edtPasswordLama = findViewById(R.id.edtPasswordLama);
        edtPasswordBaru = findViewById(R.id.edtPasswordBaru);
        edtKonfirmasiPassword = findViewById(R.id.edtKonfirmasiPassword);

        btnSimpanPassword = findViewById(R.id.btnSimpanPassword);

        // Ambil username guru dari session
        SessionManager sessionManager = new SessionManager(this);

        HashMap<String, String> user = sessionManager.getSessionData();

        usernameGuru = user.get(sessionManager.USERNAME);

        // Inisialisasi API


        btnKembali.setOnClickListener(v -> finish());

        btnSimpanPassword.setOnClickListener(v -> validasiPassword());
    }

    private void validasiPassword() {

        String passwordLama =
                edtPasswordLama.getText().toString();

        String passwordBaru =
                edtPasswordBaru.getText().toString();

        String konfirmasiPassword =
                edtKonfirmasiPassword.getText().toString();

        if (usernameGuru == null || usernameGuru.trim().isEmpty()) {
            Toast.makeText(
                    this,
                    "Username guru tidak ditemukan. Silakan login ulang.",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        if (passwordLama.isEmpty()) {
            edtPasswordLama.setError("Password lama wajib diisi");
            edtPasswordLama.requestFocus();
            return;
        }

        if (passwordBaru.isEmpty()) {
            edtPasswordBaru.setError("Password baru wajib diisi");
            edtPasswordBaru.requestFocus();
            return;
        }

        if (passwordBaru.length() < 8) {
            edtPasswordBaru.setError("Password minimal 8 karakter");
            edtPasswordBaru.requestFocus();
            return;
        }

        if (konfirmasiPassword.isEmpty()) {
            edtKonfirmasiPassword.setError(
                    "Konfirmasi password wajib diisi"
            );
            edtKonfirmasiPassword.requestFocus();
            return;
        }

        if (!passwordBaru.equals(konfirmasiPassword)) {
            edtKonfirmasiPassword.setError(
                    "Konfirmasi password tidak sama"
            );
            edtKonfirmasiPassword.requestFocus();
            return;
        }

        if (passwordLama.equals(passwordBaru)) {
            edtPasswordBaru.setError(
                    "Password baru harus berbeda dari password lama"
            );
            edtPasswordBaru.requestFocus();
            return;
        }

        kirimUbahPassword(passwordLama, passwordBaru);
    }

    private void kirimUbahPassword(
            String passwordLama,
            String passwordBaru
    ) {

        btnSimpanPassword.setEnabled(false);
        btnSimpanPassword.setText("MENYIMPAN...");

        UbahPasswordRequestJson request =
                new UbahPasswordRequestJson();

        request.setUsername_guru(usernameGuru);
        request.setPassword_lama(passwordLama);
        request.setPassword_baru(passwordBaru);
        api = UtilsAPI.getApiService();
        api.ubah_password(request).enqueue(
                new Callback<UbahPasswordResponseJson>() {

                    @Override
                    public void onResponse(
                            Call<UbahPasswordResponseJson> call,
                            Response<UbahPasswordResponseJson> response
                    ) {

                        btnSimpanPassword.setEnabled(true);
                        btnSimpanPassword.setText("SIMPAN PASSWORD");

                        if (response.isSuccessful() && response.body() != null) {

                            UbahPasswordResponseJson hasil = response.body();

                            if ("1".equals(hasil.getStatus())) {

                                Toast.makeText(
                                        UbahPasswordActivity.this,
                                        hasil.getMessage(),
                                        Toast.LENGTH_LONG
                                ).show();

                                // Kosongkan form setelah berhasil
                                edtPasswordLama.setText("");
                                edtPasswordBaru.setText("");
                                edtKonfirmasiPassword.setText("");

                                finish();

                            } else {

                                Toast.makeText(
                                        UbahPasswordActivity.this,
                                        hasil.getMessage(),
                                        Toast.LENGTH_LONG
                                ).show();
                            }

                        } else {

                            Toast.makeText(
                                    UbahPasswordActivity.this,
                                    "Server gagal memproses permintaan.",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<UbahPasswordResponseJson> call,
                            Throwable t
                    ) {

                        btnSimpanPassword.setEnabled(true);
                        btnSimpanPassword.setText("SIMPAN PASSWORD");

                        Toast.makeText(
                                UbahPasswordActivity.this,
                                "Koneksi gagal: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}
