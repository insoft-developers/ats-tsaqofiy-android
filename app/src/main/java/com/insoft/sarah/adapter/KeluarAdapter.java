package com.insoft.sarah.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.CekoutActivity;
import com.insoft.sarah.R;
import com.insoft.sarah.model.Keluar;

import java.util.List;

public class KeluarAdapter extends RecyclerView.Adapter<KeluarAdapter.ViewHolder> {

    private Context context;
    private List<Keluar> datajadwal;

    public KeluarAdapter(Context context, List<Keluar> datajadwal) {
        this.context = context;
        this.datajadwal = datajadwal;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_keluar, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Keluar item = datajadwal.get(position);

        // WAKTU ABSENSI
        holder.txtJamMasuk.setText(item.getJam_masuk());
        holder.txtJamKeluar.setText(item.getJam_keluar());

        // WAKTU GURU
        holder.txtGuruMasuk.setText(item.getGuru_masuk());
        holder.txtGuruKeluar.setText(item.getGuru_keluar());

        // NAMA GURU
        holder.txtGuru.setText(item.getGuru());

        // KETERANGAN
        holder.txtKeterangan.setText(item.getKeterangan());
        holder.txtShiftName.setText(item.getNama_jadwal());
        holder.txtSubtitle.setText(item.getSubtitle());

        // KLIK ITEM UNTUK CEK-OUT
        holder.rootlayout.setOnClickListener(view -> {

            int currentPosition = holder.getAdapterPosition();

            if (currentPosition == RecyclerView.NO_POSITION) {
                return;
            }

            Keluar data = datajadwal.get(currentPosition);

            Intent intent = new Intent(context, CekoutActivity.class);

            intent.putExtra("id_absensi", data.getId());
            intent.putExtra("id_studi", data.getId_studi());
            intent.putExtra("id_kelas", data.getId_kelas());
            intent.putExtra("kode_kelas", data.getKode_kelas());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return datajadwal != null ? datajadwal.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        private TextView txtJamMasuk;
        private TextView txtJamKeluar;
        private TextView txtGuruMasuk;
        private TextView txtGuruKeluar;
        private TextView txtGuru;
        private TextView txtKeterangan;

        private TextView txtShiftName;
        private TextView txtSubtitle;

        private LinearLayout rootlayout;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtJamMasuk = itemView.findViewById(R.id.txt_jam_masuk);
            txtJamKeluar = itemView.findViewById(R.id.txt_jam_keluar);

            txtGuruMasuk = itemView.findViewById(R.id.txt_guru_masuk);
            txtGuruKeluar = itemView.findViewById(R.id.txt_guru_keluar);

            txtGuru = itemView.findViewById(R.id.txt_guru);
            txtKeterangan = itemView.findViewById(R.id.txt_keterangan);

            txtShiftName = itemView.findViewById(R.id.txt_shift_name);
            txtSubtitle = itemView.findViewById(R.id.txt_subtitle);

            rootlayout = itemView.findViewById(R.id.rootlayout);
        }
    }
}
