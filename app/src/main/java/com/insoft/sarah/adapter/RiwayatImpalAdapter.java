package com.insoft.sarah.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.R;
import com.insoft.sarah.model.RiwayatImpal;

import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RiwayatImpalAdapter
        extends RecyclerView.Adapter<RiwayatImpalAdapter.ViewHolder> {

    private final List<RiwayatImpal> data;

    public RiwayatImpalAdapter(List<RiwayatImpal> data) {
        this.data = data;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTanggal, txtHariJam, txtStatus;
        TextView txtGuruAsal, txtKelas, txtStudi;
        TextView txtAlasan, txtGaji;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTanggal = itemView.findViewById(R.id.txtTanggal);
            txtHariJam = itemView.findViewById(R.id.txtHariJam);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            txtGuruAsal = itemView.findViewById(R.id.txtGuruAsal);
            txtKelas = itemView.findViewById(R.id.txtKelas);
            txtStudi = itemView.findViewById(R.id.txtStudi);
            txtAlasan = itemView.findViewById(R.id.txtAlasan);
            txtGaji = itemView.findViewById(R.id.txtGaji);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_riwayat_impal, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        RiwayatImpal item = data.get(position);

        holder.txtTanggal.setText(formatTanggal(item.getTanggal()));

        holder.txtHariJam.setText(
                nilai(item.getHari(), "-") + " • "
                        + formatJam(item.getJam_masuk())
                        + " - "
                        + formatJam(item.getJam_keluar())
        );

        holder.txtGuruAsal.setText(
                nilai(item.getNama_guru_asal(), "-")
        );

        holder.txtKelas.setText(
                nilai(item.getNama_kelas(), "-")
        );

        holder.txtStudi.setText(
                nilai(item.getNama_studi(), "-")
        );

        holder.txtAlasan.setText(
                "Alasan: " + nilai(item.getAlasan(), "-")
        );

        holder.txtGaji.setText(formatRupiah(item.getGaji_impal()));

        if ("1".equals(item.getStatus())) {
            holder.txtStatus.setText("Diterima");
            holder.txtStatus.setTextColor(0xFF087A55);
            holder.txtStatus.setBackgroundColor(0xFFE3F5EC);
        } else {
            holder.txtStatus.setText("Status " + nilai(item.getStatus(), "-"));
            holder.txtStatus.setTextColor(0xFFE65100);
            holder.txtStatus.setBackgroundColor(0xFFFFF0E0);
        }
    }

    private String nilai(String value, String defaultValue) {
        if (value == null || value.trim().isEmpty()
                || "null".equalsIgnoreCase(value)) {
            return defaultValue;
        }
        return value;
    }

    private String formatJam(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "-";
        }

        if (value.length() >= 5) {
            return value.substring(0, 5);
        }

        return value;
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

    private String formatRupiah(String nominal) {
        try {
            double angka = Double.parseDouble(
                    nilai(nominal, "0")
            );

            NumberFormat format = NumberFormat.getCurrencyInstance(
                    new Locale("id", "ID")
            );

            format.setMaximumFractionDigits(0);
            format.setMinimumFractionDigits(0);

            return format.format(angka);

        } catch (Exception e) {
            return "Rp0";
        }
    }

    @Override
    public int getItemCount() {
        return data.size();
    }
}
