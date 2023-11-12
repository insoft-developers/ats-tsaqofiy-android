package com.insoft.attsaqofiy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.insoft.attsaqofiy.adapter.AbsenAdapter;
import com.insoft.attsaqofiy.adapter.JadwalAdapter;
import com.insoft.attsaqofiy.json.MonitoringResponseJson;
import com.insoft.attsaqofiy.model.Monitor;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

public class MonitorActivity extends AppCompatActivity {
    private LinearLayout layoutsemua, layoutterlambat, layoutcepatpulang, layouttidakmasuk;
    private TextView txtsemua, txtterlambat, txtcepatpulang, txttidakmasuk;
    private RegisterAPI registerAPI;
    private ArrayList<Monitor> semualist;
    private ArrayList<Monitor> terlambatlist;
    private ArrayList<Monitor> cepatpulanglist;
    private ArrayList<Monitor> tidakmasuklist;
    private ProgressBar loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monitor);

        semualist = new ArrayList<>();
        terlambatlist = new ArrayList<>();
        cepatpulanglist = new ArrayList<>();
        tidakmasuklist = new ArrayList<>();

        layoutsemua = findViewById(R.id.layoutsemua);
        layoutterlambat = findViewById(R.id.layoutterlambat);
        layoutcepatpulang = findViewById(R.id.layoutcepatpulang);
        layouttidakmasuk = findViewById(R.id.layouttidakmasuk);
        txtsemua = findViewById(R.id.txtsemuaguru);
        txtterlambat = findViewById(R.id.txtterlambat);
        txtcepatpulang = findViewById(R.id.txtcepatpulang);
        txttidakmasuk = findViewById(R.id.txttidakmasuk);
        loading = findViewById(R.id.loading);
        fetchdata();



    }

    private void fetchdata() {
        loading.setVisibility(View.VISIBLE);
        registerAPI = UtilsAPI.getApiService();
        registerAPI.dashboard().enqueue(new Callback<MonitoringResponseJson>() {
            @Override
            public void onResponse(Call<MonitoringResponseJson> call, retrofit2.Response<MonitoringResponseJson> response) {
                if (response.isSuccessful()) {
                    loading.setVisibility(View.GONE);
                    String totalguru = String.valueOf(response.body().getTotalguru());
                    String totalterlambat = String.valueOf(response.body().getTotalterlambat());
                    String totalcepatpulang = String.valueOf(response.body().getTotalcepatpulang());
                    String totaltidakmasuk = String.valueOf(response.body().getTotaltidakmasuk());

                    semualist = response.body().getListabsen();
                    terlambatlist = response.body().getListterlambat();
                    cepatpulanglist = response.body().getListcepatpulang();
                    tidakmasuklist = response.body().getListtidakmasuk();

                    txtsemua.setText(totalguru);
                    txtterlambat.setText(totalterlambat);
                    txtcepatpulang.setText(totalcepatpulang);
                    txttidakmasuk.setText(totaltidakmasuk);

                    layoutsemua.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Intent intent = new Intent(MonitorActivity.this, ListActivity.class);
                            intent.putExtra("datalist", semualist);
                            intent.putExtra("judul", "List Absensi Hari Ini");
                            startActivity(intent);
                        }
                    });

                    layoutterlambat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Intent intent = new Intent(MonitorActivity.this, ListActivity.class);
                            intent.putExtra("datalist", terlambatlist);
                            intent.putExtra("judul", "List Absensi Terlambat");
                            startActivity(intent);
                        }
                    });

                    layoutcepatpulang.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Intent intent = new Intent(MonitorActivity.this, ListActivity.class);
                            intent.putExtra("datalist", cepatpulanglist);
                            intent.putExtra("judul", "List Absensi Cepat Pulang");
                            startActivity(intent);
                        }
                    });

                    layouttidakmasuk.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Intent intent = new Intent(MonitorActivity.this, ListActivity.class);
                            intent.putExtra("datalist", tidakmasuklist);
                            intent.putExtra("judul", "List Kelas Tidak Ada Guru");
                            startActivity(intent);
                        }
                    });


                } else {
                    loading.setVisibility(View.GONE);
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<MonitoringResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(MonitorActivity.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}