package com.insoft.sarah;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.insoft.sarah.adapter.IzinAdapter;
import com.insoft.sarah.interfaces.IzinInterface;
import com.insoft.sarah.json.IzinHapusRequestJson;
import com.insoft.sarah.json.IzinHapusResponseJson;
import com.insoft.sarah.json.IzinListRequestJson;
import com.insoft.sarah.json.IzinListResponseJson;

import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;

public class IzinActivity extends AppCompatActivity implements IzinInterface {
    private SessionManager sessionManager;
    private RegisterAPI registerAPI;
    private RecyclerView rvlist;
    private FloatingActionButton fabtambah;
    private ProgressBar loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_izin);
        sessionManager = new SessionManager(this);
        registerAPI = UtilsAPI.getApiService();
        rvlist = findViewById(R.id.rv_list);
        loading = findViewById(R.id.loading);
        fabtambah = findViewById(R.id.fabtambah);

        HashMap<String, String> user = sessionManager.getSessionData();
        int idguru = Integer.parseInt(user.get(sessionManager.ID));
        int monitor = Integer.parseInt(user.get(sessionManager.MONITOR));

        fetchdaata(idguru, monitor);
        LinearLayoutManager llm = new LinearLayoutManager(this);
        rvlist.setLayoutManager(llm);

        fabtambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(IzinActivity.this, IzinActivityTambah.class);
                startActivity(intent);
            }
        });

    }

    private void fetchdaata(int idguru, int monitor) {
        loading.setVisibility(View.VISIBLE);
        IzinListRequestJson param = new IzinListRequestJson();
        param.setIdguru(idguru);
        param.setMonitor(monitor);
        registerAPI.izinlist(param).enqueue(new Callback<IzinListResponseJson>() {
            @Override
            public void onResponse(Call<IzinListResponseJson> call, retrofit2.Response<IzinListResponseJson> response) {
                loading.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    IzinAdapter adapter = new IzinAdapter(IzinActivity.this, response.body().getData(), IzinActivity.this);
                    adapter.notifyDataSetChanged();
                    rvlist.setAdapter(adapter);
                } else {
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<IzinListResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(IzinActivity.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    public void confirm(int idata) {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(IzinActivity.this);
        alertDialogBuilder.setTitle("Hapus atau Edit Data");
        alertDialogBuilder.setIcon(R.drawable.ic_info);

        alertDialogBuilder
                .setMessage("Silahkan Pilih Hapus Atau Edit")
                .setCancelable(false)
                .setPositiveButton("Cancel",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int id) {
                        dialog.cancel();
                    }
                })
                .setNeutralButton("Hapus",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int id) {
                        deletedata(idata);
                    }
                })
                .setNegativeButton("Edit",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int id) {
                        editdata(idata);

                    }
                });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();

    }

    private void editdata(int idata) {
        Intent intent = new Intent(IzinActivity.this, IzinEditActivity.class);
        intent.putExtra("idata", idata);
        startActivity(intent);
    }

    private void deletedata(int id) {
        loading.setVisibility(View.VISIBLE);
        IzinHapusRequestJson param = new IzinHapusRequestJson();
        param.setId(id);
        registerAPI.izinhapus(param).enqueue(new Callback<IzinHapusResponseJson>() {
            @Override
            public void onResponse(Call<IzinHapusResponseJson> call, retrofit2.Response<IzinHapusResponseJson> response) {
                loading.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    String res = response.body().getResultcode();
                    String pesan = response.body().getPesan();
                    if(res.equalsIgnoreCase("00")) {
                        finish();
                        startActivity(getIntent());
                        Toast.makeText(IzinActivity.this, pesan , Toast.LENGTH_LONG).show();
                    }
                } else {
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<IzinHapusResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(IzinActivity.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void ondelete(int id) {
        confirm(id);
    }

    @Override
    public void onedit(int id) {

    }
}