
package com.insoft.sarah.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.R;
import com.insoft.sarah.model.JadwalAbsensi;

import java.util.List;

public class JadwalAbsensiAdapter extends RecyclerView.Adapter<JadwalAbsensiAdapter.ViewHolder> {

    private List<JadwalAbsensi> list;
    private OnJadwalClickListener listener;

    public interface OnJadwalClickListener {
        void onJadwalClick(JadwalAbsensi jadwal);
    }

    public JadwalAbsensiAdapter(List<JadwalAbsensi> list,
                                OnJadwalClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_jadwal_absensi, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        JadwalAbsensi jadwal = list.get(position);

        holder.txtNama.setText(jadwal.getNama_jadwal());
        holder.txtKeterangan.setText(jadwal.getKeterangan());

        holder.txtJamMasuk.setText(formatJam(jadwal.getJam_masuk()));
        holder.txtJamPulang.setText(formatJam(jadwal.getJam_pulang()));

        holder.txtBatasMasuk.setText(
                "Masuk: " +
                        formatJam(jadwal.getJam_masuk_awal()) +
                        " - " +
                        formatJam(jadwal.getJam_masuk_akhir())
        );

        holder.txtBatasPulang.setText(
                "Pulang: " +
                        formatJam(jadwal.getJam_pulang_awal()) +
                        " - " +
                        formatJam(jadwal.getJam_pulang_akhir())
        );

        holder.btnPilih.setOnClickListener(v -> {
            if (listener != null) {
                listener.onJadwalClick(jadwal);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onJadwalClick(jadwal);
            }
        });
    }

    private String formatJam(String jam) {
        if (jam == null || jam.isEmpty()) {
            return "-";
        }

        return jam.length() >= 5 ? jam.substring(0, 5) : jam;
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtNama, txtKeterangan;
        TextView txtJamMasuk, txtJamPulang;
        TextView txtBatasMasuk, txtBatasPulang;
        TextView btnPilih;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNama = itemView.findViewById(R.id.txtNamaJadwal);
            txtKeterangan = itemView.findViewById(R.id.txtKeterangan);

            txtJamMasuk = itemView.findViewById(R.id.txtJamMasuk);
            txtJamPulang = itemView.findViewById(R.id.txtJamPulang);

            txtBatasMasuk = itemView.findViewById(R.id.txtBatasMasuk);
            txtBatasPulang = itemView.findViewById(R.id.txtBatasPulang);

            btnPilih = itemView.findViewById(R.id.btnPilihJadwal);
        }
    }
}
