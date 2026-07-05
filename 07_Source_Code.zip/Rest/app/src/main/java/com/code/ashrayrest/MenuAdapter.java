package com.code.ashrayrest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    public interface OnItemClickListener { void onAddToCart(MenuItem item); }

    private List<MenuItem> menuItems;
    private OnItemClickListener listener;

    public MenuAdapter(List<MenuItem> menuItems, OnItemClickListener listener) {
        this.menuItems = menuItems;
        this.listener  = listener;
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu_user, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = menuItems.get(position);

        holder.itemName.setText(item.getName());
        holder.itemPrice.setText("₹" + item.getPrice());

        String desc = item.getDescription();
        if (desc != null && !desc.isEmpty()) {
            holder.tvDescription.setText(desc);
            holder.tvDescription.setVisibility(View.VISIBLE);
        } else {
            holder.tvDescription.setVisibility(View.GONE);
        }

        String cat = item.getCategory();
        if (cat != null && !cat.isEmpty()) {
            holder.tvCategoryBadge.setText(cat);
            holder.tvCategoryBadge.setVisibility(View.VISIBLE);
        } else {
            holder.tvCategoryBadge.setVisibility(View.GONE);
        }

        String url = item.getImageUrl();
        if (url != null && !url.isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(url)
                    .placeholder(categoryDrawable(cat))
                    .error(categoryDrawable(cat))
                    .centerCrop()
                    .into(holder.imgMenuItem);
        } else if (item.getImageRes() != 0) {
            holder.imgMenuItem.setImageResource(item.getImageRes());
        } else {
            holder.imgMenuItem.setImageResource(categoryDrawable(cat));
        }

        holder.addButton.setOnClickListener(v -> {
            if (listener != null) listener.onAddToCart(item);
        });
    }

    @Override
    public int getItemCount() { return menuItems.size(); }

    private int categoryDrawable(String cat) {
        if (cat == null) return R.drawable.maincourse;
        switch (cat) {
            case "Starters":    return R.drawable.starters;
            case "Soup":        return R.drawable.soup;
            case "Main Course": return R.drawable.maincourse;
            case "Dal":         return R.drawable.dal;
            case "Roti":        return R.drawable.bread;
            case "Rice":        return R.drawable.rice;
            case "Salads":      return R.drawable.salads;
            case "Desserts":    return R.drawable.deserts;
            case "Beverages":   return R.drawable.beverages;
            case "Chaat":       return R.drawable.chaat;
            case "Thali":       return R.drawable.thali;
            default:            return R.drawable.maincourse;
        }
    }

    static class MenuViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMenuItem;
        TextView itemName, itemPrice, tvDescription, tvCategoryBadge;
        MaterialButton addButton;

        public MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMenuItem     = itemView.findViewById(R.id.imgMenuItemUser);
            itemName        = itemView.findViewById(R.id.menuName);
            itemPrice       = itemView.findViewById(R.id.menuPrice);
            tvDescription   = itemView.findViewById(R.id.tvMenuDescription);
            tvCategoryBadge = itemView.findViewById(R.id.tvCategoryBadge);
            addButton       = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}
