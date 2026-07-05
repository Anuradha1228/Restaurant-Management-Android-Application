package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.CartItem;
import com.ashray.restaurant.models.MenuItem;
import com.ashray.restaurant.utils.CartManager;
import com.bumptech.glide.Glide;

import java.util.List;

/**
 * Adapter for displaying menu items with quantity controls and add-to-cart.
 */
public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.VH> {

    private final List<MenuItem> items;
    private final int[] quantities;

    public MenuAdapter(List<MenuItem> items) {
        this.items = items;
        this.quantities = new int[500]; // max items
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_menu, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MenuItem item = items.get(position);
        h.tvName.setText(item.getName());
        h.tvDescription.setText(item.getDescription());
        h.tvPrice.setText(String.format("₹%.0f", item.getPrice()));
        h.tvQuantity.setText(String.valueOf(quantities[position]));

        // Load image
        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            Glide.with(h.ivImage.getContext()).load(item.getImageUrl()).into(h.ivImage);
        }

        h.btnIncrement.setOnClickListener(v -> {
            quantities[position]++;
            h.tvQuantity.setText(String.valueOf(quantities[position]));
            updateCart(item, quantities[position], h.etInstructions.getText().toString());
        });

        h.btnDecrement.setOnClickListener(v -> {
            if (quantities[position] > 0) {
                quantities[position]--;
                h.tvQuantity.setText(String.valueOf(quantities[position]));
                if (quantities[position] == 0) {
                    // Remove from cart
                    CartManager.getInstance().getCartItems().removeIf(
                        c -> c.getMenuItemId().equals(item.getId()));
                } else {
                    updateCart(item, quantities[position], h.etInstructions.getText().toString());
                }
            }
        });
    }

    private void updateCart(MenuItem item, int qty, String instructions) {
        if (qty > 0) {
            CartItem cartItem = new CartItem(item.getId(), item.getName(), item.getPrice(), qty, instructions);
            CartManager.getInstance().addItem(cartItem);
        }
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvDescription, tvPrice, tvQuantity;
        ImageButton btnIncrement, btnDecrement;
        EditText etInstructions;

        VH(View v) {
            super(v);
            ivImage = v.findViewById(R.id.ivFoodImage);
            tvName = v.findViewById(R.id.tvItemName);
            tvDescription = v.findViewById(R.id.tvItemDescription);
            tvPrice = v.findViewById(R.id.tvItemPrice);
            tvQuantity = v.findViewById(R.id.tvQuantity);
            btnIncrement = v.findViewById(R.id.btnIncrement);
            btnDecrement = v.findViewById(R.id.btnDecrement);
            etInstructions = v.findViewById(R.id.etInstructions);
        }
    }
}
