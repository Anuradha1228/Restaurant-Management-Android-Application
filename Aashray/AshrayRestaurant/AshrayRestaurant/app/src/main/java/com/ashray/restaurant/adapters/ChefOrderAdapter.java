package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.CartItem;
import com.ashray.restaurant.models.Order;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Adapter for chef's order list with status management.
 */
public class ChefOrderAdapter extends RecyclerView.Adapter<ChefOrderAdapter.VH> {

    private final List<Order> orders;
    private final OnCompleteListener listener;

    public interface OnCompleteListener {
        void onComplete(String orderId);
    }

    public ChefOrderAdapter(List<Order> orders, OnCompleteListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chef_order, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Order order = orders.get(position);
        h.tvOrderId.setText("Order #" + order.getId().substring(0, Math.min(6, order.getId().length())));
        h.tvTableNumber.setText(order.getTableNumber() > 0 ?
            "Table " + order.getTableNumber() : "No table");
        h.tvStatus.setText(order.getStatus().toUpperCase());

        // Build items string
        StringBuilder items = new StringBuilder();
        StringBuilder instructions = new StringBuilder();
        if (order.getItems() != null) {
            for (CartItem item : order.getItems()) {
                items.append("• ").append(item.getName()).append(" x").append(item.getQuantity()).append("\n");
                if (item.getSpecialInstructions() != null && !item.getSpecialInstructions().isEmpty()) {
                    instructions.append("→ ").append(item.getName()).append(": ")
                        .append(item.getSpecialInstructions()).append("\n");
                }
            }
        }
        h.tvItems.setText(items.toString().trim());
        h.tvInstructions.setText(instructions.toString().trim());
        h.tvInstructions.setVisibility(instructions.length() > 0 ? View.VISIBLE : View.GONE);

        // Show/hide complete button
        boolean isPending = "pending".equals(order.getStatus());
        h.btnComplete.setVisibility(isPending ? View.VISIBLE : View.GONE);
        h.btnComplete.setOnClickListener(v -> listener.onComplete(order.getId()));
    }

    @Override public int getItemCount() { return orders.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvTableNumber, tvItems, tvInstructions, tvStatus;
        MaterialButton btnComplete;
        VH(View v) {
            super(v);
            tvOrderId = v.findViewById(R.id.tvOrderId);
            tvTableNumber = v.findViewById(R.id.tvTableNumber);
            tvItems = v.findViewById(R.id.tvOrderItems);
            tvInstructions = v.findViewById(R.id.tvSpecialInstructions);
            tvStatus = v.findViewById(R.id.tvOrderStatus);
            btnComplete = v.findViewById(R.id.btnMarkCompleted);
        }
    }
}
