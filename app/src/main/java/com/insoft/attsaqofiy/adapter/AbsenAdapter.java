package com.insoft.attsaqofiy.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.insoft.attsaqofiy.CekinActivity;
import com.insoft.attsaqofiy.R;
import com.insoft.attsaqofiy.model.Jadwal;
import com.insoft.attsaqofiy.model.Monitor;

import java.util.List;

public class AbsenAdapter extends RecyclerView.Adapter<AbsenAdapter.ViewHolder>  {

    private Context context;
    private List<Monitor> datajadwal;

    public AbsenAdapter(Context context, List<Monitor> datajadwal) {
        this.context = context;
        this.datajadwal = datajadwal;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_absen, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {

        holder.txtkelas.setText("Kelas : "+datajadwal.get(position).getKelas());
        holder.txtstudi.setText("Pelajaran : "+datajadwal.get(position).getBidang_studi());
        holder.txtjam.setText("Jadwal : "+datajadwal.get(position).getJam_masuk()+"-"+datajadwal.get(position).getJam_keluar());
        holder.txtguru.setText("Pengajar : "+datajadwal.get(position).getGuru());
        holder.txtcekin.setText("Guru Cekin : "+datajadwal.get(position).getGuru_masuk());
        holder.txtcekout.setText("Guru Cekout : "+datajadwal.get(position).getGuru_keluar());
        holder.txtket.setText("Catatan : "+datajadwal.get(position).getKeterangan());

    }

    @Override
    public int getItemCount() {
        return datajadwal.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {


        private TextView txtkelas, txtstudi, txtjam, txtguru, txtcekin, txtcekout, txtket;
        private LinearLayout rootlayout;


        public ViewHolder(View itemView) {
            super(itemView);

            txtkelas = itemView.findViewById(R.id.txt_kelas);
            txtstudi = itemView.findViewById(R.id.txt_pelajaran);
            txtjam = itemView.findViewById(R.id.txt_jam);
            txtguru = itemView.findViewById(R.id.txt_guru);
            txtcekin = itemView.findViewById(R.id.txt_cekin);
            txtcekout = itemView.findViewById(R.id.txt_cekout);
            txtket = itemView.findViewById(R.id.txt_keterangan);
            rootlayout = itemView.findViewById(R.id.rootlayout);

        }
    }

}

