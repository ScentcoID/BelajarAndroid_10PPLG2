package com.example.belajarandroid_10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdapterListMusic extends RecyclerView.Adapter<AdapterListMusic.ViewHolder> {

    private ArrayList<DataModelMusic> ListMusik;

    // OBJEK LISTENER UNTUK MENYAMBUNGKAN KE ACTIVITY.
    private OnItemClickListener listener;

    // Constructor
    public AdapterListMusic(ArrayList<DataModelMusic> ListMusik, OnItemClickListener listener) {
        this.ListMusik = ListMusik;
        this.listener = listener;
    }

    // Interface click
    public interface OnItemClickListener {
        void onItemClick(DataModelMusic data);
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNamaAlbum;
        TextView tvNamaMusik;
        TextView tvNamaBand;
        ImageView imgAlbum;
        LinearLayout cardMusik;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNamaAlbum = itemView.findViewById(R.id.tvNamaAlbum);
            tvNamaMusik = itemView.findViewById(R.id.tvNamaMusik);
            tvNamaBand  = itemView.findViewById(R.id.tvNamaBand);
            imgAlbum    = itemView.findViewById(R.id.imgAlbum);
            cardMusik   = itemView.findViewById(R.id.cardMusik);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_adapter_music, parent, false);

        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DataModelMusic data = ListMusik.get(position);

        holder.tvNamaAlbum.setText(data.getNamaAlbum());
        holder.tvNamaBand.setText(data.getNamaBand());
        holder.tvNamaMusik.setText(data.getNamaLagu());
        holder.imgAlbum.setImageResource(data.getGambar());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(data);
            }
        });
    }

    @Override
    public int getItemCount() {
        return ListMusik.size();
    }
}
