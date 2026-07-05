package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.CartItem;

import java.util.List;

/**
 * Adapter for bill line items.
 */
public class BillAdapter extends RecyclerView.Adapter<BillAdapter.VH> {

    private final List<CartItem> items;

    public BillAdapter(List<CartItem> items) {
        this.items = items;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bill, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        CartItem item = items.get(position);
        h.tvName.setText(item.getName());
        h.tvQty.setText("x" + item.getQuantity());
        h.tvPrice.setText(String.format("₹%.0f", item.getTotalPrice()));
    }

    @Override public int getItemCount() { return items != null ? items.size() : 0; }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvQty, tvPrice;
        VH(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvBillItemName);
            tvQty = v.findViewById(R.id.tvBillItemQty);
            tvPrice = v.findViewById(R.id.tvBillItemPrice);
        }
    }
}
