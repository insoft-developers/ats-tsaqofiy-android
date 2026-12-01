package com.insoft.sarah;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.insoft.sarah.json.IzinDetailRequestJson;
import com.insoft.sarah.json.IzinDetailResponseJson;
import com.insoft.sarah.json.IzinHapusRequestJson;
import com.insoft.sarah.json.IzinHapusResponseJson;
import com.insoft.sarah.model.Izin;
import com.squareup.picasso.Picasso;

import java.util.HashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;

import static com.insoft.sarah.Contants.FOTOBUKTI;

public class IzinDetailActivity extends AppCompatActivity {
    private TextView tanggal, namaguru, jenis, tglizin, keterangan, status;
    private ImageView gambarbukti;
    private RegisterAPI registerAPI;
    private ProgressBar loading;
    private List<Izin> izin;
    private Button btnapprove;
    private SessionManager sessionManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_izin_detail);
        registerAPI = UtilsAPI.getApiService();
        sessionManager = new SessionManager(this);
        tanggal = findViewById(R.id.tanggal);
        namaguru = findViewById(R.id.namaguru);
        jenis = findViewById(R.id.jenis);
        tglizin = findViewById(R.id.tglizin);
        keterangan = findViewById(R.id.keterangan);
        status = findViewById(R.id.status);
        gambarbukti = findViewById(R.id.gambarbukti);
        loading = findViewById(R.id.loading);
        btnapprove = findViewById(R.id.btnapprove);
        int id = getIntent().getIntExtra("id", 0);
        fetchdata(id);

        HashMap<String, String> users = sessionManager.getSessionData();
        int monitoring = Integer.parseInt(users.get(sessionManager.MONITOR));
        if(monitoring == 1) {
            btnapprove.setVisibility(View.VISIBLE);
            btnapprove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    confirm(id);
                }
            });
        }


    }


    public void confirm(int idata) {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(IzinDetailActivity.this);
        alertDialogBuilder.setTitle("Approve Data");
        alertDialogBuilder.setIcon(R.drawable.ic_info);

        alertDialogBuilder
                .setMessage("Approve Data..?")
                .setCancelable(false)
                .setPositiveButton("Yes",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int id) {
                        approve(idata);
                    }
                })
                .setNegativeButton("Cancel",new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int id) {
                        dialog.cancel();

                    }
                });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.show();
    }

    private void approve(int idata) {
        loading.setVisibility(View.VISIBLE);
        IzinHapusRequestJson param = new IzinHapusRequestJson();
        param.setId(idata);
        registerAPI.izinapprove(param).enqueue(new Callback<IzinHapusResponseJson>() {
            @Override
            public void onResponse(Call<IzinHapusResponseJson> call, retrofit2.Response<IzinHapusResponseJson> response) {
                loading.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    String res = response.body().getResultcode();
                    if(res.equalsIgnoreCase("00")) {
                        Intent intent = new Intent(IzinDetailActivity.this, IzinActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                    }
                } else {
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<IzinHapusResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(IzinDetailActivity.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void fetchdata(int id) {
        loading.setVisibility(View.VISIBLE);
        IzinDetailRequestJson param = new IzinDetailRequestJson();
        param.setId(id);
        registerAPI.izindetail(param).enqueue(new Callback<IzinDetailResponseJson>() {
            @Override
            public void onResponse(Call<IzinDetailResponseJson> call, retrofit2.Response<IzinDetailResponseJson> response) {
                loading.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    String res = response.body().getResultcode();
                    izin = response.body().getData();
                    if(res.equalsIgnoreCase("00")){
                        tanggal.setText(izin.get(0).getTanggal());
                        namaguru.setText(izin.get(0).getNama_guru());
                        jenis.setText(izin.get(0).getJenis_izin());
                        tglizin.setText(izin.get(0).getTgl_izin_awal()+" s.d "+izin.get(0).getTgl_izin_akhir());
                        keterangan.setText(izin.get(0).getKeterangan());
                        int st = izin.get(0).getStatus();
                        if(st == 0) {
                            status.setText("Diajukan");
                        } else {
                            status.setText("Disetujui");
                        }
                        String urlfoto = FOTOBUKTI+izin.get(0).getGambar();

                        String gb = izin.get(0).getGambar();
                        if(gb.isEmpty()) {
                            gambarbukti.setImageResource(R.drawable.image_placeholder);
                        } else {
                            Picasso.with(IzinDetailActivity.this).load(urlfoto).into(gambarbukti);
                            gambarbukti.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent();
                                    intent.setAction(Intent.ACTION_VIEW);
                                    intent.addCategory(Intent.CATEGORY_BROWSABLE);
                                    intent.setData(Uri.parse(urlfoto));
                                    startActivity(intent);
                                }
                            });
                        }


                    }
                } else {
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<IzinDetailResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(IzinDetailActivity.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }


}