package com.insoft.sarah.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.R;
import com.insoft.sarah.RegisterAPI;
import com.insoft.sarah.SessionManager;
import com.insoft.sarah.UtilsAPI;
import com.insoft.sarah.json.JadwalResponseJson;
import com.insoft.sarah.model.Impal;
import com.insoft.sarah.json.AmbilImpalRequestJson;
import com.insoft.sarah.json.AmbilImpalResponseJson;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ImpalAdapter extends RecyclerView.Adapter<ImpalAdapter.ViewHolder> {

    private final Context context;
    private final List<Impal> dataImpal;
    private  RegisterAPI api;

    private final boolean tampilkanTombolAmbil;


    public ImpalAdapter(Context context, List<Impal> dataImpal,  boolean tampilkanTombolAmbil) {
        this.context = context;
        this.dataImpal = dataImpal;
        this.tampilkanTombolAmbil = tampilkanTombolAmbil;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_impal, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {
        Impal item = dataImpal.get(position);

        holder.txtTanggal.setText(formatTanggal(item.getTanggal()));
        holder.txtStudi.setText(item.getNama_studi());
        holder.txtKelas.setText("Kelas " + item.getNama_kelas());
        holder.txtGuru.setText(item.getNama_guru_asal());

        holder.txtJam.setText(
                item.getJam_masuk() + " - " + item.getJam_keluar()
        );

        holder.txtGaji.setText(formatRupiah(item.getGaji_impal()));
        holder.txtAlasan.setText("Alasan: " + item.getAlasan());

        if (tampilkanTombolAmbil) {
            holder.btnAmbil.setVisibility(View.VISIBLE);
        } else {
            holder.btnAmbil.setVisibility(View.GONE);
        }

        // Tombol ambil impal
        if (tampilkanTombolAmbil) {
            holder.btnAmbil.setOnClickListener(v -> {

                new AlertDialog.Builder(context)
                        .setTitle("Ambil Jadwal Impal")
                        .setMessage("Apakah Anda yakin ingin mengambil jadwal ini?")
                        .setPositiveButton("Ya, Ambil", (dialog, which) -> {
                            ambilImpal(item);
                        })
                        .setNegativeButton("Batal", null)
                        .show();
            });
        } else {
            holder.btnAmbil.setOnClickListener(null);
        }

        // Tidak lagi membuka halaman scan ketika item diklik
        holder.rootlayout.setOnClickListener(null);
    }

    private void ambilImpal(Impal item) {

        SessionManager sessionManager = new SessionManager(context);

        HashMap<String, String> user = sessionManager.getSessionData();

        String idGuruString = user.get(sessionManager.ID);

        if (idGuruString == null || idGuruString.isEmpty()) {
            Toast.makeText(context,
                    "ID guru tidak ditemukan. Silakan login kembali.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        int idGuru = Integer.parseInt(idGuruString);

        AmbilImpalRequestJson param = new AmbilImpalRequestJson();
        param.setId_impal(item.getId());
        param.setId_guru(idGuru);

        // TODO: Ganti ApiClient dan ApiInterface sesuai nama class Retrofit proyek.
        api = UtilsAPI.getApiService();

        api.ambil_impal(param).enqueue(new Callback<AmbilImpalResponseJson>() {
            @Override
            public void onResponse(
                    Call<AmbilImpalResponseJson> call,
                    Response<AmbilImpalResponseJson> response
            ) {
                if (response.isSuccessful() && response.body() != null) {

                    AmbilImpalResponseJson result = response.body();

                    Toast.makeText(
                            context,
                            result.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();

                    if (Boolean.TRUE.equals(result.getSuccess())) {
                        dataImpal.remove(item);
                        notifyDataSetChanged();
                    }

                } else {
                    Toast.makeText(context, "Gagal mengambil jadwal impal.",
                            Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(
                    Call<AmbilImpalResponseJson> call,
                    Throwable t
            ) {
                Toast.makeText(context,
                        "Koneksi gagal: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private String formatRupiah(String nominal) {
        try {
            long nilai = Long.parseLong(nominal);
            NumberFormat format = NumberFormat.getNumberInstance(
                    new Locale("id", "ID")
            );
            return "Rp" + format.format(nilai);
        } catch (Exception e) {
            return "Rp" + nominal;
        }
    }

    private String formatTanggal(String tanggal) {
        try {
            SimpleDateFormat input = new SimpleDateFormat(
                    "yyyy-MM-dd", Locale.getDefault()
            );

            SimpleDateFormat output = new SimpleDateFormat(
                    "dd MMMM yyyy", new Locale("id", "ID")
            );

            Date date = input.parse(tanggal);

            if (date != null) {
                return output.format(date);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tanggal;
    }

    @Override
    public int getItemCount() {
        return dataImpal == null ? 0 : dataImpal.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTanggal, txtStudi, txtKelas, txtGuru;
        TextView txtJam, txtGaji, txtAlasan;
        TextView btnAmbil;
        LinearLayout rootlayout;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            rootlayout = itemView.findViewById(R.id.rootlayout);
            txtTanggal = itemView.findViewById(R.id.txt_tanggal);
            txtStudi = itemView.findViewById(R.id.txt_studi);
            txtKelas = itemView.findViewById(R.id.txt_kelas);
            txtGuru = itemView.findViewById(R.id.txt_guru);
            txtJam = itemView.findViewById(R.id.txt_jam);
            txtGaji = itemView.findViewById(R.id.txt_gaji);
            txtAlasan = itemView.findViewById(R.id.txt_alasan);
            btnAmbil = itemView.findViewById(R.id.btn_ambil_impal);
        }
    }
}
