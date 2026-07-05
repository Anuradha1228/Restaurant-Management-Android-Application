package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.MenuItem;
import com.bumptech.glide.Glide;

import java.util.List;

/**
 * Admin menu list adapter with edit/delete actions.
 */
public class AdminMenuAdapter extends RecyclerView.Adapter<AdminMenuAdapter.VH> {

    private final List<MenuItem> items;
    private final OnActionListener editListener, deleteListener;

    public interface OnActionListener {
        void onAction(int position);
    }

    public AdminMenuAdapter(List<MenuItem> items, OnActionListener edit, OnActionListener delete) {
        this.items = items;
        this.editListener = edit;
        this.deleteListener = delete;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_menu, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MenuItem item = items.get(position);
        h.tvName.setText(item.getName());
        h.tvPrice.setText(String.format("₹%.0f", item.getPrice()));
        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            Glide.with(h.ivImage.getContext()).load(item.getImageUrl()).into(h.ivImage);
        }
        h.btnEdit.setOnClickListener(v -> editListener.onAction(position));
        h.btnDelete.setOnClickListener(v -> deleteListener.onAction(position));
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvPrice;
        ImageButton btnEdit, btnDelete;
        VH(View v) {
            super(v);
            ivImage = v.findViewById(R.id.ivItemImage);
            tvName = v.findViewById(R.id.tvName);
            tvPrice = v.findViewById(R.id.tvPrice);
            btnEdit = v.findViewById(R.id.btnEdit);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}
