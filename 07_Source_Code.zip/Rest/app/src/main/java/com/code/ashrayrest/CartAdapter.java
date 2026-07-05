package com.code.ashrayrest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private List<MenuItem> cartList;
    private Runnable updateCartSummary;

    public CartAdapter(List<MenuItem> cartList, Runnable updateCartSummary) {
        this.cartList = cartList;
        this.updateCartSummary = updateCartSummary;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cart_item, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        MenuItem item = cartList.get(position);

        holder.itemName.setText(item.getName());
        holder.itemPrice.setText("₹" + (item.getPrice() * item.getQuantity()));
        holder.itemQty.setText(String.valueOf(item.getQuantity()));
        holder.itemImage.setImageResource(item.getImageRes());

        // Increment
        holder.incrementBtn.setOnClickListener(v -> {
            item.setQuantity(item.getQuantity() + 1);
            notifyItemChanged(position);
            updateCartSummary.run();
        });

        // Decrement
        holder.decrementBtn.setOnClickListener(v -> {
            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
                notifyItemChanged(position);
                updateCartSummary.run();
            }
        });
        holder.removeBtn.setOnClickListener(v -> {
            cartList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cartList.size());
            updateCartSummary.run();
        });
    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public int getAdapterTotal() {
        int total = 0;
        for (MenuItem item : cartList) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        TextView itemName, itemPrice, itemQty;
        ImageView itemImage;
        Button incrementBtn, decrementBtn, removeBtn;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.itemName);
            itemPrice = itemView.findViewById(R.id.itemPrice);
            itemQty = itemView.findViewById(R.id.itemQty);
            itemImage = itemView.findViewById(R.id.itemImage);
            incrementBtn = itemView.findViewById(R.id.incrementBtn);
            decrementBtn = itemView.findViewById(R.id.decrementBtn);
            removeBtn = itemView.findViewById(R.id.removeBtn); // Added
        }
    }
}
