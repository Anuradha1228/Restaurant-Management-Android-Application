package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.CartItem;

import java.util.List;

/**
 * Adapter for cart items display.
 */
public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {

    private final List<CartItem> items;
    private final OnRemoveListener removeListener;

    public interface OnRemoveListener {
        void onRemove(int position);
    }

    public CartAdapter(List<CartItem> items, OnRemoveListener listener) {
        this.items = items;
        this.removeListener = listener;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        CartItem item = items.get(position);
        h.tvName.setText(item.getName());
        h.tvQty.setText("x" + item.getQuantity());
        h.tvPrice.setText(String.format("₹%.0f", item.getTotalPrice()));
        h.tvInstructions.setText(item.getSpecialInstructions());
        h.tvInstructions.setVisibility(
            item.getSpecialInstructions() != null && !item.getSpecialInstructions().isEmpty()
                ? View.VISIBLE : View.GONE);
        h.btnRemove.setOnClickListener(v -> removeListener.onRemove(position));
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvQty, tvPrice, tvInstructions;
        ImageButton btnRemove;
        VH(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvCartItemName);
            tvQty = v.findViewById(R.id.tvCartItemQty);
            tvPrice = v.findViewById(R.id.tvCartItemPrice);
            tvInstructions = v.findViewById(R.id.tvCartItemInstructions);
            btnRemove = v.findViewById(R.id.btnRemove);
        }
    }
}
