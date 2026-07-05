package com.code.ashrayrest;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChefOrdersAdapter extends RecyclerView.Adapter<ChefOrdersAdapter.OrderViewHolder> {

    public interface OnOrderActionListener {
        void onStartOrder(int position);
        void onDoneOrder(int position);
    }

    private List<Order> orders;
    private OnOrderActionListener listener;

    public ChefOrdersAdapter(List<Order> orders, OnOrderActionListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order_chef, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);

        holder.tvCustomer.setText("Customer: " + order.getCustomerName());
        holder.tvPayment.setText("Payment: " + order.getPaymentMethod());

        StringBuilder sb = new StringBuilder();
        for (MenuItem item : order.getItems()) {
            sb.append(item.getName())
                    .append(" x").append(item.getQuantity())
                    .append(" = ₹").append(item.getPrice() * item.getQuantity())
                    .append("\n");
        }
        holder.tvItems.setText(sb.toString());

        String instructions = order.getSpecialInstructions();
        if (instructions != null && !instructions.isEmpty()) {
            holder.tvSpecialInstructions.setVisibility(View.VISIBLE);
            holder.tvSpecialInstructions.setText("Note: " + instructions);
        } else {
            holder.tvSpecialInstructions.setVisibility(View.GONE);
        }

        holder.btnStart.setOnClickListener(v -> listener.onStartOrder(position));
        holder.btnDone.setOnClickListener(v -> listener.onDoneOrder(position));
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvCustomer, tvAddress, tvPayment, tvItems, tvSpecialInstructions;
        MaterialButton btnStart, btnDone;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCustomer            = itemView.findViewById(R.id.tvCustomer);
            tvAddress             = itemView.findViewById(R.id.tvAddress);
            tvPayment             = itemView.findViewById(R.id.tvPayment);
            tvItems               = itemView.findViewById(R.id.tvItems);
            tvSpecialInstructions = itemView.findViewById(R.id.tvSpecialInstructions);
            btnStart = itemView.findViewById(R.id.btnStartOrder);
            btnDone  = itemView.findViewById(R.id.btnDoneOrder);
        }
    }
}
