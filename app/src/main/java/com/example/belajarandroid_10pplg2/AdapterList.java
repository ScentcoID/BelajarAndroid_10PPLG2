package com.example.belajarandroid_10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterList extends RecyclerView.Adapter<AdapterList.ViewHolder> {

    private List<DataModel> listSiswa;

    // OBJEK LISTENER UNTUK MENYAMBUNGKAN KE ACTIVITY.
    private OnItemClickListener listener;

    // Constructor
    public AdapterList(List<DataModel> listSiswa, OnItemClickListener listener) {
        this.listSiswa = listSiswa;
        this.listener = listener;
    }

    // Interface click
    public interface OnItemClickListener {
        void onItemClick(DataModel data);
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvnamasiswa;
        TextView tvAbsen;
        TextView tvalamat;
        ImageView imgdummy;
        LinearLayout cardsiswa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvnamasiswa = itemView.findViewById(R.id.tvnamasiswa);
            tvAbsen = itemView.findViewById(R.id.tvnoAbsen);
            tvalamat = itemView.findViewById(R.id.tvalamat);
            imgdummy = itemView.findViewById(R.id.imgDummy);
            cardsiswa = itemView.findViewById(R.id.cardSiswa);
        }
    }

    @NonNull
    @Override
    public AdapterList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_layout, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DataModel data = listSiswa.get(position);

        holder.tvnamasiswa.setText(data.getNama());
        holder.tvAbsen.setText(data.getAbsen());
        holder.tvalamat.setText(data.getAlamat());
        holder.imgdummy.setImageResource(data.getDummy());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(data);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listSiswa.size();
    }
}
