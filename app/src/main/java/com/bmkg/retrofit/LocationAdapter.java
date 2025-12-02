package com.bmkg.retrofit;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bmkg.retrofit.model.Location;
import java.util.List;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.ViewHolder> {
    private List<Location> list;
    private OnItemClick listener;

    public interface OnItemClick {
        void onClick(Location location);
    }

    public LocationAdapter(List<Location> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_location, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Location loc = list.get(position);

        // Set Nama Wilayah
        if (loc.getName() != null) {
            holder.name.setText(loc.getName());
        } else {
            holder.name.setText("Nama Tidak Terbaca");
        }

        // Logika Pintar:
        // Jika kodenya ada (misal di level Kecamatan), tampilkan.
        // Jika kodenya kosong (misal di level Kabupaten), sembunyikan teks kodenya.
        if (loc.getCode() != null && !loc.getCode().isEmpty()) {
            holder.code.setVisibility(View.VISIBLE);
            holder.code.setText(loc.getCode());
        } else {
            holder.code.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> listener.onClick(loc));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, code;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvName);
            code = itemView.findViewById(R.id.tvCode);
        }
    }
}