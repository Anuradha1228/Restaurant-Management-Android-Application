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

public class MenuManageAdapter extends RecyclerView.Adapter<MenuManageAdapter.MenuViewHolder> {

    public interface OnDeleteClickListener { void onDelete(MenuItem item, int position); }
    public interface OnEditClickListener   { void onEdit(MenuItem item, int position); }

    private List<MenuItem> menuList;
    private OnDeleteClickListener deleteListener;
    private OnEditClickListener editListener;

    public MenuManageAdapter(List<MenuItem> menuList,
                             OnDeleteClickListener deleteListener,
                             OnEditClickListener editListener) {
        this.menuList       = menuList;
        this.deleteListener = deleteListener;
        this.editListener   = editListener;
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu_manage, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = menuList.get(position);

        holder.menuName.setText(item.getName());
        holder.menuPrice.setText("₹" + item.getPrice());

        String desc = item.getDescription();
        holder.tvDescription.setText(desc);
        holder.tvDescription.setVisibility(desc.isEmpty() ? View.GONE : View.VISIBLE);

        String cat = item.getCategory();
        holder.tvCategory.setText(cat.isEmpty() ? "General" : cat);

        // Load image: URL → Glide; fallback to category drawable
        String url = item.getImageUrl();
        if (url != null && !url.isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(url)
                    .placeholder(categoryDrawable(cat))
                    .error(categoryDrawable(cat))
                    .centerCrop()
                    .into(holder.imgMenuItem);
        } else {
            holder.imgMenuItem.setImageResource(categoryDrawable(cat));
        }

        holder.deleteBtn.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) deleteListener.onDelete(item, pos);
        });
        holder.editBtn.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) editListener.onEdit(item, pos);
        });
    }

    @Override
    public int getItemCount() { return menuList.size(); }

    private int categoryDrawable(String cat) {
        if (cat == null) return R.drawable.maincourse;
        switch (cat) {
            case "Starters":   return R.drawable.starters;
            case "Soup":       return R.drawable.soup;
            case "Main Course":return R.drawable.maincourse;
            case "Dal":        return R.drawable.dal;
            case "Roti":       return R.drawable.bread;
            case "Rice":       return R.drawable.rice;
            case "Salads":     return R.drawable.salads;
            case "Desserts":   return R.drawable.deserts;
            case "Beverages":  return R.drawable.beverages;
            case "Chaat":      return R.drawable.chaat;
            case "Thali":      return R.drawable.thali;
            default:           return R.drawable.maincourse;
        }
    }

    static class MenuViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMenuItem;
        TextView menuName, menuPrice, tvDescription, tvCategory;
        MaterialButton deleteBtn, editBtn;

        public MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMenuItem   = itemView.findViewById(R.id.imgMenuItem);
            menuName      = itemView.findViewById(R.id.menuName);
            menuPrice     = itemView.findViewById(R.id.menuPrice);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvCategory    = itemView.findViewById(R.id.tvCategory);
            deleteBtn     = itemView.findViewById(R.id.deleteBtn);
            editBtn       = itemView.findViewById(R.id.editBtn);
        }
    }
}
