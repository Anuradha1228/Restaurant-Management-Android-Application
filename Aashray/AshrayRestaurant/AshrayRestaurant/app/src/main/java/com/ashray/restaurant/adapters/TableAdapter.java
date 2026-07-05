package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.TableInfo;

import java.util.List;

/**
 * Adapter for table grid with visual availability indicators.
 */
public class TableAdapter extends RecyclerView.Adapter<TableAdapter.VH> {

    private final List<TableInfo> tables;
    private final OnTableClickListener listener;
    private int selectedPosition = -1;

    public interface OnTableClickListener {
        void onTableClick(int position);
    }

    public TableAdapter(List<TableInfo> tables, OnTableClickListener listener) {
        this.tables = tables;
        this.listener = listener;
    }

    public void setSelectedPosition(int pos) {
        int old = selectedPosition;
        selectedPosition = pos;
        if (old >= 0) notifyItemChanged(old);
        notifyItemChanged(pos);
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_table, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        TableInfo table = tables.get(position);
        h.tvNumber.setText("T" + table.getTableNumber());
        h.tvCapacity.setText(table.getCapacity() + " seats");
        h.tvStatus.setText(table.isAvailable() ? "Available" : "Booked");

        // Set background based on status
        if (position == selectedPosition) {
            h.layout.setBackgroundResource(R.drawable.table_selected);
        } else if (table.isAvailable()) {
            h.layout.setBackgroundResource(R.drawable.table_available);
        } else {
            h.layout.setBackgroundResource(R.drawable.table_booked);
        }

        h.itemView.setOnClickListener(v -> listener.onTableClick(position));
    }

    @Override public int getItemCount() { return tables.size(); }

    static class VH extends RecyclerView.ViewHolder {
        LinearLayout layout;
        TextView tvNumber, tvCapacity, tvStatus;
        VH(View v) {
            super(v);
            layout = v.findViewById(R.id.tableLayout);
            tvNumber = v.findViewById(R.id.tvTableNumber);
            tvCapacity = v.findViewById(R.id.tvTableCapacity);
            tvStatus = v.findViewById(R.id.tvTableStatus);
        }
    }
}
