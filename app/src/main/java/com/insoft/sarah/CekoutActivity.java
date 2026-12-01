
package com.insoft.sarah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.zxing.Result;

import com.insoft.sarah.json.CekoutRequestJson;
import com.insoft.sarah.json.CekoutResponseJson;

import java.util.HashMap;

import me.dm7.barcodescanner.zxing.ZXingScannerView;
import retrofit2.Call;
import retrofit2.Callback;

import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

public class CekoutActivity extends AppCompatActivity
        implements ZXingScannerView.ResultHandler {


    private FrameLayout rootLayout;
    private TextView txtPesanScan;
    private Button btnRescan;

    private static final int REQUEST_CAMERA = 100;
    private static final int REQUEST_LOCATION = 101;

    private ZXingScannerView mScannerView;
    private FusedLocationProviderClient client;

    private SessionManager sessionManager;
    private RegisterAPI registerAPI;

    private boolean cameraStarted = false;
    private boolean processing = false;
    private boolean activityResumed = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mScannerView = new ZXingScannerView(this);

        // Layout utama
        rootLayout = new FrameLayout(this);
        rootLayout.addView(mScannerView);

        // Pesan kegagalan
        txtPesanScan = new TextView(this);
        txtPesanScan.setTextColor(Color.WHITE);
        txtPesanScan.setTextSize(16);
        txtPesanScan.setGravity(Gravity.CENTER);
        txtPesanScan.setPadding(30, 20, 30, 20);
        txtPesanScan.setBackgroundColor(Color.parseColor("#174D35"));
        txtPesanScan.setVisibility(View.GONE);

        FrameLayout.LayoutParams pesanParams =
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT,
                        Gravity.CENTER_HORIZONTAL | Gravity.CENTER_VERTICAL
                );

        pesanParams.setMargins(30, 0, 30, 100);
        rootLayout.addView(txtPesanScan, pesanParams);

        // Tombol scan ulang
        btnRescan = new Button(this);
        btnRescan.setText("SCAN ULANG");
        btnRescan.setTextColor(Color.WHITE);
        btnRescan.setTextSize(16);
        btnRescan.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.parseColor("#174D35")
                )
        );
        btnRescan.setVisibility(View.GONE);

        FrameLayout.LayoutParams buttonParams =
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT,
                        Gravity.BOTTOM
                );

        buttonParams.setMargins(40, 0, 40, 50);
        rootLayout.addView(btnRescan, buttonParams);

        btnRescan.setOnClickListener(v -> {
            btnRescan.setVisibility(View.GONE);
            txtPesanScan.setVisibility(View.GONE);

            processing = false;
            startCameraIfReady();
        });

        setContentView(rootLayout);

        sessionManager = new SessionManager(this);
        registerAPI = UtilsAPI.getApiService();
        client = LocationServices.getFusedLocationProviderClient(this);

        requestRequiredPermissions();
    }

    // =========================================
    // PERMISSION
    // =========================================

    private void requestRequiredPermissions() {

        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA
            );

            return;
        }

        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    REQUEST_LOCATION
            );

            return;
        }

        startCameraIfReady();
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode, permissions, grantResults
        );

        if (requestCode == REQUEST_CAMERA) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                requestRequiredPermissions();

            } else {
                Toast.makeText(
                        this,
                        "Izin kamera diperlukan untuk scan QR",
                        Toast.LENGTH_LONG
                ).show();

                finish();
            }

        } else if (requestCode == REQUEST_LOCATION) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                startCameraIfReady();

            } else {
                Toast.makeText(
                        this,
                        "Izin lokasi diperlukan untuk proses absensi",
                        Toast.LENGTH_LONG
                ).show();

                finish();
            }
        }
    }

    // =========================================
    // CAMERA LIFECYCLE
    // =========================================

    private void startCameraIfReady() {

        if (!activityResumed ||
                cameraStarted ||
                processing ||
                isFinishing()) {
            return;
        }

        boolean cameraPermission =
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED;

        boolean locationPermission =
                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        if (!cameraPermission || !locationPermission) {
            return;
        }

        try {
            mScannerView.setResultHandler(this);
            mScannerView.startCamera();

            cameraStarted = true;

        } catch (RuntimeException e) {

            cameraStarted = false;

            Log.e("CAMERA_ERROR", "Gagal membuka kamera", e);

            Toast.makeText(
                    this,
                    "Kamera gagal dibuka. Silakan coba kembali.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void stopCameraSafely() {

        if (mScannerView != null && cameraStarted) {

            try {
                mScannerView.stopCamera();
            } catch (RuntimeException e) {
                Log.e("CAMERA_ERROR", "Gagal menghentikan kamera", e);
            }

            cameraStarted = false;
        }
    }

    private void resumeScanning() {

        processing = false;

        if (!activityResumed || isFinishing()) {
            return;
        }

        if (cameraStarted) {
            try {
                mScannerView.resumeCameraPreview(this);
            } catch (RuntimeException e) {
                Log.e("CAMERA_ERROR", "Gagal melanjutkan preview", e);
                stopCameraSafely();
                startCameraIfReady();
            }
        } else {
            startCameraIfReady();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        activityResumed = true;

        startCameraIfReady();
    }

    @Override
    protected void onPause() {

        activityResumed = false;

        stopCameraSafely();

        super.onPause();
    }

    @Override
    protected void onDestroy() {

        stopCameraSafely();

        super.onDestroy();
    }

    // =========================================
    // SCAN QR CODE
    // =========================================

    @Override
    public void handleResult(Result result) {

        if (processing || result == null) {
            return;
        }

        processing = true;

        // Kamera langsung berhenti setelah QR terbaca
        stopCameraSafely();

        String kodeScan = result.getText();

        int idabsen = getIntent().getIntExtra("id_absensi", 0);
        int idstudi = getIntent().getIntExtra("id_studi", 0);
        int idkelas = getIntent().getIntExtra("id_kelas", 0);

        String kodekelas = getIntent().getStringExtra("kode_kelas");

        ambilLokasiDanCheckout(
                idabsen,
                idstudi,
                idkelas,
                kodeScan
        );
    }

    // =========================================
    // GET LOCATION
    // =========================================

    private void ambilLokasiDanCheckout(
            int idabsen,
            int idstudi,
            int idkelas,
            String kodekelas) {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {



            showRetry("Izin lokasi belum tersedia");
            return;
        }

        client.getLastLocation()
                .addOnSuccessListener(this, location -> {

                    if (location == null) {

                        showRetry("Lokasi belum tersedia. Aktifkan GPS dan tekan SCAN ULANG.");
                        return;
                    }

                    String latitude =
                            String.valueOf(location.getLatitude());

                    String longitude =
                            String.valueOf(location.getLongitude());

                    prosescekout(
                            idabsen,
                            idstudi,
                            idkelas,
                            kodekelas,
                            latitude,
                            longitude
                    );
                })
                .addOnFailureListener(this, e -> {

                    Log.e("LOCATION_ERROR", "Gagal mengambil lokasi", e);



                    showRetry("Gagal mengambil lokasi: " + e.getMessage());
                });
    }

    // =========================================
    // PROSES CHECKOUT API
    // =========================================

    private void prosescekout(
            int idabsen,
            int idstudi,
            int idkelas,
            String kodekelas,
            String latitude,
            String longitude) {

        HashMap<String, String> user =
                sessionManager.getSessionData();

        String idguru = user.get(sessionManager.ID);

        if (idguru == null || idguru.trim().isEmpty()) {



            showRetry("Data guru tidak ditemukan");
            return;
        }

        CekoutRequestJson param = new CekoutRequestJson();

        param.setIdabsen(idabsen);
        param.setIdguru(Integer.parseInt(idguru));
        param.setKodekelas(kodekelas);
        param.setIdstudi(idstudi);
        param.setIdkelas(idkelas);
        param.setLatitude(latitude);
        param.setLongitude(longitude);

        registerAPI.cekout(param).enqueue(
                new Callback<CekoutResponseJson>() {

                    @Override
                    public void onResponse(
                            Call<CekoutResponseJson> call,
                            retrofit2.Response<CekoutResponseJson> response) {

                        if (isFinishing()) {
                            return;
                        }

                        if (response.isSuccessful() &&
                                response.body() != null) {

                            String status =
                                    response.body().getStatus();

                            String pesan =
                                    response.body().getPesan();

                            if ("1".equalsIgnoreCase(status)) {

                                stopCameraSafely();

                                Intent intent = new Intent(
                                        CekoutActivity.this,
                                        SuksesOutActivity.class
                                );

                                intent.putExtra(
                                        "keterangancekin",
                                        pesan
                                );

                                intent.addFlags(
                                        Intent.FLAG_ACTIVITY_CLEAR_TOP
                                );

                                startActivity(intent);
                                finish();

                            } else {

                                showRetry(pesan);
                            }

                        } else{

                            showRetry("Gagal memproses checkout. HTTP " +
                                    response.code());
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<CekoutResponseJson> call,
                            Throwable t) {

                        if (isFinishing()) {
                            return;
                        }

                        Log.e(
                                "CEKOUT_ERROR",
                                "API gagal",
                                t
                        );


                        showRetry("System error: " + t.getLocalizedMessage());
                    }
                }
        );
    }

    private void showRetry(String pesan) {

        // Hentikan kamera sepenuhnya
        stopCameraSafely();

        processing = true;

        txtPesanScan.setText(
                pesan != null && !pesan.trim().isEmpty()
                        ? pesan
                        : "Absensi pulang gagal. Silakan coba kembali."
        );

        txtPesanScan.setVisibility(View.VISIBLE);
        btnRescan.setVisibility(View.VISIBLE);
    }
}
