package com.insoft.sarah;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.insoft.sarah.json.CekStatusMasukRequestJson;
import com.insoft.sarah.json.CekStatusMasukResponseJson;

import java.util.ArrayList;
import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;

public class MainActivity extends AppCompatActivity {
    SessionManager sessionManager;
    private TextView txtnamaguru, txtlogout, txtmonitor;
    String idsession, kodesession, gurusession, usrsession, monitorsession;
    private RegisterAPI registerAPI;
    private Button btnmasuk, btnkeluar, btnimpal, btnizin, btnriwayat, btnpengaturan;
    private ImageView foto;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        registerAPI = UtilsAPI.getApiService();
        showCustomDialog();
        sessionManager = new SessionManager(this);

        check_permission();
        if(Build.VERSION.SDK_INT >= 30){
            check_permission_android11();
        }

        txtnamaguru = findViewById(R.id.txt_nama_guru);
        txtlogout = findViewById(R.id.txtLogout);
        btnmasuk = findViewById(R.id.btnmasuk);
        btnkeluar = findViewById(R.id.btnkeluar);
        txtmonitor = findViewById(R.id.txtmonitor);
        btnimpal = findViewById(R.id.btnimpal);
        btnizin = findViewById(R.id.btnizin);
        btnriwayat = findViewById(R.id.btnriwayat);
        btnpengaturan = findViewById(R.id.btnpengaturan);
        foto = findViewById(R.id.foto);

        MediaPlayer mp = MediaPlayer.create(this, R.raw.alarmd);

        foto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                mp.start();
            }
        });


        HashMap<String, String> user = sessionManager.getSessionData();
        idsession = user.get(sessionManager.ID);
        kodesession = user.get(sessionManager.KODE);
        gurusession = user.get(sessionManager.GURU);
        usrsession = user.get(sessionManager.USERNAME);
        monitorsession = user.get(sessionManager.MONITOR);

        txtnamaguru.setText(gurusession);


        txtlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sessionManager.logout();
            }
        });

        btnmasuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cekStatusMasuk();
            }
        });

        btnkeluar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, KeluarActivity.class);
                startActivity(intent);
            }
        });

        btnimpal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, NoteacherActivity.class);
                startActivity(intent);
            }
        });

        btnizin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, IzinActivity.class);
                startActivity(intent);
            }
        });

        btnriwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, RiwayatActivity.class);
                startActivity(intent);
            }
        });

        btnpengaturan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PengaturanActivity.class);
                startActivity(intent);
            }
        });

        if(monitorsession.equalsIgnoreCase("1")) {
            txtmonitor.setVisibility(View.VISIBLE);
            txtmonitor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(MainActivity.this, MonitorActivity.class);
                    startActivity(intent);
                }
            });
        }
        else {
            txtmonitor.setVisibility(View.GONE);
        }

    }



    private void check_permission() {
        if(ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.ACCESS_FINE_LOCATION) +
                ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.ACCESS_COARSE_LOCATION) +
                ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.READ_PHONE_STATE) +
                ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.CAMERA) +
                ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) +
                ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED){
            if(ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                    Manifest.permission.ACCESS_FINE_LOCATION)||
                    ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                            Manifest.permission.ACCESS_COARSE_LOCATION)||
                    ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                            Manifest.permission.READ_PHONE_STATE)||
                    ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                            Manifest.permission.CAMERA)||
                    ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                            Manifest.permission.READ_EXTERNAL_STORAGE)||
                    ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE)){

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Grant Those Permission");
                builder.setMessage("Access Fine Location, Coarse Location, Camera, Read and Write External Storage");
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ActivityCompat.requestPermissions(
                                MainActivity.this,
                                new String[]{
                                        Manifest.permission.ACCESS_FINE_LOCATION,
                                        Manifest.permission.ACCESS_COARSE_LOCATION,
                                        Manifest.permission.READ_PHONE_STATE,
                                        Manifest.permission.CAMERA,
                                        Manifest.permission.READ_EXTERNAL_STORAGE,
                                        Manifest.permission.WRITE_EXTERNAL_STORAGE
                                },
                                123
                        );
                    }
                });
                builder.setNegativeButton("Cancel", null);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();

            }else{
                ActivityCompat.requestPermissions(
                        MainActivity.this,
                        new String[]{
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION,
                                Manifest.permission.READ_PHONE_STATE,
                                Manifest.permission.CAMERA,
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE
                        },
                        123
                );
            }
        }else{
            Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_SHORT).show();
        }
    }


    private void check_permission_android11() {
        if(ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.READ_PHONE_NUMBERS) != PackageManager.PERMISSION_GRANTED){
            if(ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                    Manifest.permission.READ_PHONE_NUMBERS)){
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Grant Those Permission");
                builder.setMessage("Read Phone Numbers");
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ActivityCompat.requestPermissions(
                                MainActivity.this,
                                new String[]{
                                        Manifest.permission.READ_PHONE_NUMBERS
                                },
                                125
                        );
                    }
                });
                builder.setNegativeButton("Cancel", null);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();

            }else{
                ActivityCompat.requestPermissions(
                        MainActivity.this,
                        new String[]{
                                Manifest.permission.READ_PHONE_NUMBERS
                        },
                        125
                );
            }
        }else{
            Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_SHORT).show();
        }
    }

    private void keluarAplikasi() {
        AlertDialog.Builder builder1 = new AlertDialog.Builder(MainActivity.this);
        builder1.setMessage("Apakah Anda Ingin Keluar Dari Aplikasi..?");
        builder1.setCancelable(true);

        builder1.setPositiveButton(
                "YA",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        finish();
                    }
                });

        builder1.setNegativeButton(
                "TIDAK",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });

        AlertDialog alert11 = builder1.create();
        alert11.show();
    }

    @Override
    public void onBackPressed() {
        keluarAplikasi();
    }


    private void showCustomDialog() {
        LocationManager lm = (LocationManager) this.getSystemService(LOCATION_SERVICE);
        if(!lm.isProviderEnabled(LocationManager.GPS_PROVIDER)){
            final String action = Settings.ACTION_LOCATION_SOURCE_SETTINGS;

            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.layout_warning_dialog);
            dialog.setCancelable(false);

            WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
            lp.copyFrom(dialog.getWindow().getAttributes());
            lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
            lp.height = WindowManager.LayoutParams.WRAP_CONTENT;

            ((Button) dialog.findViewById(R.id.bt_close)).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(action));
                }
            });

            ((Button) dialog.findViewById(R.id.bt_restart)).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    restartActivity();
                }
            });

            dialog.show();
            dialog.getWindow().setAttributes(lp);

        }
    }

    private void restartActivity() {
        Intent intent = getIntent();
        finish();
        startActivity(intent);
    }



    private void cekStatusMasuk() {

        HashMap<String, String> user = sessionManager.getSessionData();
        String idguru = user.get(sessionManager.ID);

        CekStatusMasukRequestJson param = new CekStatusMasukRequestJson();
        param.setIdguru(Integer.parseInt(idguru));

        registerAPI.cekstatusmasuk(param).enqueue(
                new Callback<CekStatusMasukResponseJson>() {

                    @Override
                    public void onResponse(
                            Call<CekStatusMasukResponseJson> call,
                            retrofit2.Response<CekStatusMasukResponseJson> response) {

                        if (response.isSuccessful() && response.body() != null) {

                            CekStatusMasukResponseJson result = response.body();

                            if ("1".equals(result.getStatus())) {

                                if (result.getSudah_absen() == 1) {

                                    Intent intent = new Intent(
                                            MainActivity.this,
                                            PelajaranHariIniActivity.class
                                    );

                                    intent.putExtra("hari", result.getHari());
                                    intent.putExtra("tanggal", result.getTanggal());

                                    // Kirim daftar pelajaran
                                    intent.putExtra(
                                            "data_pelajaran",
                                            new ArrayList<>(result.getData())
                                    );

                                    startActivity(intent);

                                } else {

                                    Intent intent = new Intent(
                                            MainActivity.this,
                                            JadwalAbsensiActivity.class
                                    );

                                    startActivity(intent);
                                }

                            } else {
                                Toast.makeText(
                                        MainActivity.this,
                                        "Gagal: " + result.getStatus(),
                                        Toast.LENGTH_SHORT
                                ).show();
                            }

                        } else {
                            Toast.makeText(
                                    MainActivity.this,
                                    "Gagal mengambil status absensi",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<CekStatusMasukResponseJson> call,
                            Throwable t) {

                        Toast.makeText(
                                MainActivity.this,
                                "Koneksi gagal: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

}