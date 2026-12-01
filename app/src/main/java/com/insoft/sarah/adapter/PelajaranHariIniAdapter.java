package com.insoft.sarah.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.R;
import com.insoft.sarah.model.DaftarPelajaran;

import java.util.List;

public class PelajaranHariIniAdapter extends RecyclerView.Adapter<PelajaranHariIniAdapter.ViewHolder> {

    private List<DaftarPelajaran> listPelajaran;

    public PelajaranHariIniAdapter(List<DaftarPelajaran> listPelajaran) {
        this.listPelajaran = listPelajaran;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pelajaran_hari_ini, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DaftarPelajaran item = listPelajaran.get(position);

        holder.txtNamaStudi.setText(item.getNama_studi());
        holder.txtNamaKelas.setText("Kelas " + item.getNama_kelas());
        holder.txtNamaGuru.setText("Guru: " + item.getNama_guru());

        holder.txtJamMasuk.setText(formatJam(item.getJam_masuk()));
        holder.txtJamKeluar.setText(formatJam(item.getJam_keluar()));

        String status = item.getStatus_pelajaran();

        if ("belum".equalsIgnoreCase(status)) {

            holder.txtStatus.setText("Belum Mengajar");
            holder.txtStatus.setTextColor(Color.parseColor("#98701A"));
            holder.txtStatus.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            Color.parseColor("#FFF4D9")
                    )
            );

        } else if ("sedang".equalsIgnoreCase(status)) {

            holder.txtStatus.setText("Sedang Mengajar");
            holder.txtStatus.setTextColor(Color.parseColor("#174D35"));
            holder.txtStatus.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            Color.parseColor("#DDEFE5")
                    )
            );

        } else {

            holder.txtStatus.setText("Selesai");
            holder.txtStatus.setTextColor(Color.parseColor("#718078"));
            holder.txtStatus.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            Color.parseColor("#EDF2EE")
                    )
            );
        }
    }

    private String formatJam(String jam) {
        if (jam == null || jam.isEmpty()) {
            return "-";
        }

        if (jam.length() >= 5) {
            return jam.substring(0, 5);
        }

        return jam;
    }

    @Override
    public int getItemCount() {
        return listPelajaran == null ? 0 : listPelajaran.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtNamaStudi;
        TextView txtNamaKelas;
        TextView txtNamaGuru;
        TextView txtJamMasuk;
        TextView txtJamKeluar;
        TextView txtStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNamaStudi = itemView.findViewById(R.id.txtNamaStudi);
            txtNamaKelas = itemView.findViewById(R.id.txtNamaKelas);
            txtNamaGuru = itemView.findViewById(R.id.txtNamaGuru);
            txtJamMasuk = itemView.findViewById(R.id.txtJamMasuk);
            txtJamKeluar = itemView.findViewById(R.id.txtJamKeluar);
            txtStatus = itemView.findViewById(R.id.txtStatus);
        }
    }
}
