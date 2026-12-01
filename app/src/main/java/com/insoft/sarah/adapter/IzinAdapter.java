package com.insoft.sarah.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.insoft.sarah.IzinDetailActivity;
import com.insoft.sarah.R;
import com.insoft.sarah.interfaces.IzinInterface;
import com.insoft.sarah.model.Izin;

import java.util.List;

public class IzinAdapter extends RecyclerView.Adapter<IzinAdapter.ViewHolder>  {

    private Context context;
    private List<Izin> izin;
    private IzinInterface izinInterface;

    public IzinAdapter(Context context, List<Izin> izin, IzinInterface izinInterface) {
        this.context = context;
        this.izin = izin;
        this.izinInterface = izinInterface;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_izin, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        holder.namaguru.setText(izin.get(position).getNama_guru());
        holder.tanggal.setText(izin.get(position).getTanggalformat());
        holder.jenis.setText(izin.get(position).getJenis_izin());
        int stat = izin.get(position).getStatus();
        if(stat == 0) {
            holder.status.setText("Diajukan");
            holder.rootlayout.setBackgroundResource(R.drawable.bg_main3);
        } else {
            holder.status.setText("Disetujui");
            holder.rootlayout.setBackgroundResource(R.drawable.bg_main2);
        }



        holder.rootlayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, IzinDetailActivity.class);
                intent.putExtra("id", izin.get(position).getId());
                context.startActivity(intent);
            }
        });

        holder.rootlayout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                int id = izin.get(position).getId();
                izinInterface.ondelete(id);
                return false;
            }
        });

    }

    @Override
    public int getItemCount() {
        return izin.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        private TextView namaguru, tanggal, jenis, status;
        private LinearLayout rootlayout;

        public ViewHolder(View itemView) {
            super(itemView);
            namaguru = itemView.findViewById(R.id.namaguru);
            tanggal = itemView.findViewById(R.id.tanggal);
            jenis = itemView.findViewById(R.id.jenis);
            status = itemView.findViewById(R.id.status);
            rootlayout = itemView.findViewById(R.id.rootlayout);

        }
    }

}

