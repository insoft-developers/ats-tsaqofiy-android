package com.insoft.sarah.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.R;
import com.insoft.sarah.model.RiwayatAbsensi;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RiwayatAbsensiAdapter extends RecyclerView.Adapter<RiwayatAbsensiAdapter.ViewHolder> {

    private final List<RiwayatAbsensi> data;

    public RiwayatAbsensiAdapter(List<RiwayatAbsensi> data) {
        this.data = data;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTanggal, txtShift, txtStatus;
        TextView txtJamMasuk, txtJamKeluar;
        TextView txtJadwalMasuk, txtJadwalKeluar;
        TextView txtKeterangan, txtKelasStudi;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTanggal = itemView.findViewById(R.id.txtTanggal);
            txtShift = itemView.findViewById(R.id.txtShift);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            txtJamMasuk = itemView.findViewById(R.id.txtJamMasuk);
            txtJamKeluar = itemView.findViewById(R.id.txtJamKeluar);
            txtJadwalMasuk = itemView.findViewById(R.id.txtJadwalMasuk);
            txtJadwalKeluar = itemView.findViewById(R.id.txtJadwalKeluar);
            txtKeterangan = itemView.findViewById(R.id.txtKeterangan);
            txtKelasStudi = itemView.findViewById(R.id.txtKelasStudi);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_riwayat_absensi, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        RiwayatAbsensi item = data.get(position);

        holder.txtTanggal.setText(formatTanggal(item.getTanggal()));

        holder.txtShift.setText(
                "Shift " + nilai(item.getNama_shift(), "-")
        );

        holder.txtStatus.setText(getStatus(item.getStatus()));

        holder.txtJamMasuk.setText(jam(item.getGuru_masuk()));
        holder.txtJamKeluar.setText(jam(item.getGuru_keluar()));

        holder.txtJadwalMasuk.setText(
                "Jadwal: " + jam(item.getJam_masuk())
        );

        holder.txtJadwalKeluar.setText(
                "Jadwal: " + jam(item.getJam_keluar())
        );

        holder.txtKeterangan.setText(
                nilai(item.getKeterangan(), "Tidak ada keterangan")
        );

        holder.txtKelasStudi.setText(
                "Kelas: " + nilai(item.getNama_kelas(), "-")
                        + " | Studi: " + nilai(item.getNama_studi(), "-")
        );

        // Warna status
        if ("2".equals(item.getStatus())) {
            holder.txtStatus.setTextColor(0xFF087A55);
            holder.txtStatus.setBackgroundColor(0xFFE3F5EC);
        } else {
            holder.txtStatus.setTextColor(0xFFE65100);
            holder.txtStatus.setBackgroundColor(0xFFFFF0E0);
        }
    }

    private String nilai(String value, String defaultValue) {
        if (value == null || value.trim().isEmpty() || "null".equalsIgnoreCase(value)) {
            return defaultValue;
        }
        return value;
    }

    private String jam(String value) {
        if (value == null || value.trim().isEmpty()
                || "00:00:00".equals(value)
                || "0000-00-00".equals(value)) {
            return "-";
        }

        if (value.length() >= 5) {
            return value.substring(0, 5);
        }

        return value;
    }

    private String getStatus(String status) {
        if ("2".equals(status)) {
            return "Selesai";
        } else if ("1".equals(status)) {
            return "Hadir";
        } else if ("0".equals(status)) {
            return "Belum";
        }
        return "Status " + nilai(status, "-");
    }

    private String formatTanggal(String tanggal) {
        if (tanggal == null || tanggal.isEmpty()
                || "0000-00-00".equals(tanggal)) {
            return "-";
        }

        try {
            SimpleDateFormat input = new SimpleDateFormat(
                    "yyyy-MM-dd", Locale.getDefault()
            );

            SimpleDateFormat output = new SimpleDateFormat(
                    "EEEE, dd MMMM yyyy", new Locale("id", "ID")
            );

            Date date = input.parse(tanggal);
            return output.format(date);

        } catch (ParseException e) {
            return tanggal;
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}
