package com.insoft.sarah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.insoft.sarah.R;
import com.insoft.sarah.adapter.JadwalAdapter;
import com.insoft.sarah.json.JadwalRequestJson;
import com.insoft.sarah.json.JadwalResponseJson;

import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;

public class MasukActivity extends AppCompatActivity {
    private RecyclerView rv_masuk;
    private RegisterAPI registerAPI;
    SessionManager sessionManager;
    String idsession, kodesession, gurusession, usrsession;
    private ProgressBar loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_masuk);
        rv_masuk = findViewById(R.id.rv_masuk);
        registerAPI = UtilsAPI.getApiService();
        sessionManager = new SessionManager(this);
        loading = findViewById(R.id.loading);

        HashMap<String, String> user = sessionManager.getSessionData();
        idsession = user.get(sessionManager.ID);
        kodesession = user.get(sessionManager.KODE);
        gurusession = user.get(sessionManager.GURU);
        usrsession = user.get(sessionManager.USERNAME);

        LinearLayoutManager layoutManager = new LinearLayoutManager(MasukActivity.this);
        rv_masuk.setLayoutManager(layoutManager);
        fetch_data();
    }

    private void fetch_data() {
        loading.setVisibility(View.VISIBLE);
        JadwalRequestJson param = new JadwalRequestJson();
        param.setIdguru(Integer.parseInt(idsession));
        registerAPI = UtilsAPI.getApiService();
        registerAPI.liststudi(param).enqueue(new Callback<JadwalResponseJson>() {
            @Override
            public void onResponse(Call<JadwalResponseJson> call, retrofit2.Response<JadwalResponseJson> response) {
                loading.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    JadwalAdapter adapter = new JadwalAdapter(MasukActivity.this, response.body().getData());
                    adapter.notifyDataSetChanged();
                    rv_masuk.setAdapter(adapter);
                } else {
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<JadwalResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(MasukActivity.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}