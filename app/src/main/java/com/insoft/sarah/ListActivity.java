package com.insoft.sarah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.insoft.sarah.adapter.AbsenAdapter;
import com.insoft.sarah.model.Monitor;

import java.util.ArrayList;

public class ListActivity extends AppCompatActivity {
    private RecyclerView rvlist;
    private RegisterAPI registerAPI;
    private ArrayList<Monitor> datalist;
    private TextView txtjudul;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        registerAPI = UtilsAPI.getApiService();
        rvlist = findViewById(R.id.rv_list);
        txtjudul = findViewById(R.id.txtjudul);
        Intent intent = getIntent();
        datalist = (ArrayList<Monitor>) intent.getSerializableExtra("datalist");
        String judul = intent.getStringExtra("judul");
        LinearLayoutManager layoutManager = new LinearLayoutManager(ListActivity.this);
        rvlist.setLayoutManager(layoutManager);
        AbsenAdapter adapter = new AbsenAdapter(ListActivity.this, datalist);
        adapter.notifyDataSetChanged();
        rvlist.setAdapter(adapter);
        txtjudul.setText(judul);


    }


}