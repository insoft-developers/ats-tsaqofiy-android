package com.insoft.sarah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.insoft.sarah.adapter.ImpalAdapter;
import com.insoft.sarah.json.ImpalResponseJson;

import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NoteacherActivity extends AppCompatActivity {

    private RecyclerView rv_masuk;
    private RegisterAPI registerAPI;
    private SessionManager sessionManager;

    private String idsession, kodesession, gurusession, usrsession;

    private ProgressBar loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_noteacher);

        rv_masuk = findViewById(R.id.rv_masuk);
        loading = findViewById(R.id.loading);

        registerAPI = UtilsAPI.getApiService();
        sessionManager = new SessionManager(this);

        HashMap<String, String> user = sessionManager.getSessionData();

        idsession = user.get(sessionManager.ID);
        kodesession = user.get(sessionManager.KODE);
        gurusession = user.get(sessionManager.GURU);
        usrsession = user.get(sessionManager.USERNAME);

        rv_masuk.setLayoutManager(
                new LinearLayoutManager(NoteacherActivity.this)
        );

        fetch_data();
    }

    private void fetch_data() {

        loading.setVisibility(View.VISIBLE);

        registerAPI.daftar_impal().enqueue(
                new Callback<ImpalResponseJson>() {

                    @Override
                    public void onResponse(
                            Call<ImpalResponseJson> call,
                            Response<ImpalResponseJson> response
                    ) {
                        loading.setVisibility(View.GONE);

                        if (response.isSuccessful() && response.body() != null) {

                            ImpalResponseJson result = response.body();

                            if ("1".equals(result.getStatus())) {

                                ImpalAdapter adapter = new ImpalAdapter(
                                        NoteacherActivity.this,
                                        result.getData(), true
                                );

                                rv_masuk.setAdapter(adapter);

                                if (result.getData() == null ||
                                        result.getData().isEmpty()) {

                                    Toast.makeText(
                                            NoteacherActivity.this,
                                            "Belum ada jadwal IMPAL tersedia",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                }

                            } else {
                                Toast.makeText(
                                        NoteacherActivity.this,
                                        result.getPesan(),
                                        Toast.LENGTH_SHORT
                                ).show();
                            }

                        } else {
                            Log.e(
                                    "IMPAL",
                                    "Response error: " + response.code()
                            );

                            Toast.makeText(
                                    NoteacherActivity.this,
                                    "Gagal mengambil data IMPAL",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ImpalResponseJson> call,
                            Throwable t
                    ) {
                        loading.setVisibility(View.GONE);

                        Log.e("IMPAL", "Error API", t);

                        Toast.makeText(
                                NoteacherActivity.this,
                                "System error: " + t.getLocalizedMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}
