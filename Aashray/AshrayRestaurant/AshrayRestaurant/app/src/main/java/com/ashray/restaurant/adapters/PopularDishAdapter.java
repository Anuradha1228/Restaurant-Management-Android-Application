package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.MenuItem;
import com.bumptech.glide.Glide;

import java.util.List;

/**
 * Adapter for popular dishes on the home screen.
 */
public class PopularDishAdapter extends RecyclerView.Adapter<PopularDishAdapter.VH> {

    private final List<MenuItem> dishes;

    public PopularDishAdapter(List<MenuItem> dishes) {
        this.dishes = dishes;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_popular_dish, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MenuItem item = dishes.get(position);
        h.tvName.setText(item.getName());
        h.tvPrice.setText(String.format("₹%.0f", item.getPrice()));
        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            Glide.with(h.ivImage.getContext()).load(item.getImageUrl()).into(h.ivImage);
        }
    }

    @Override public int getItemCount() { return dishes.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvPrice;
        VH(View v) {
            super(v);
            ivImage = v.findViewById(R.id.ivDishImage);
            tvName = v.findViewById(R.id.tvDishName);
            tvPrice = v.findViewById(R.id.tvDishPrice);
        }
    }
}
