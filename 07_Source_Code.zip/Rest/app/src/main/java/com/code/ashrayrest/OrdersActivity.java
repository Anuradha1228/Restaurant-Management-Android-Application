package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class OrdersActivity extends AppCompatActivity {

    private RecyclerView ordersRecyclerView;
    private View tvNoOrders;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);
        WinInsets.applyWithBottomNav(this, R.id.bottomNavAdmin);

        ordersRecyclerView = findViewById(R.id.ordersRecyclerView);
        tvNoOrders         = findViewById(R.id.tvNoOrders);
        bottomNav          = findViewById(R.id.bottomNavAdmin);

        ordersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        setupBottomNav();
        loadOrders();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }

    private void loadOrders() {
        ArrayList<Order> orders = OrderData.getAllOrders();
        if (orders.isEmpty()) {
            tvNoOrders.setVisibility(View.VISIBLE);
            ordersRecyclerView.setVisibility(View.GONE);
        } else {
            tvNoOrders.setVisibility(View.GONE);
            ordersRecyclerView.setVisibility(View.VISIBLE);
            ordersRecyclerView.setAdapter(new OrdersAdapter(orders));
        }
    }

    private void setupBottomNav() {
        bottomNav.setSelectedItemId(R.id.nav_orders);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                return true;
            } else if (id == R.id.nav_orders) {
                return true;
            } else if (id == R.id.nav_menu) {
                startActivity(new Intent(this, MenuManagement.class));
                return true;
            } else if (id == R.id.nav_chef) {
                startActivity(new Intent(this, page1.class));
                return true;
            } else if (id == R.id.nav_feedback) {
                startActivity(new Intent(this, AdminFeedbackActivity.class));
                return true;
            }
            return false;
        });
    }

    // ---- Inner adapter for orders ----
    private static class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.VH> {

        private final ArrayList<Order> orders;

        OrdersAdapter(ArrayList<Order> orders) {
            this.orders = orders;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_order_admin, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int position) {
            Order o = orders.get(position);
            h.tvOrderNum.setText("#" + (position + 1));
            h.tvCustomer.setText(o.getCustomerName());
            h.tvPayment.setText(o.getPaymentMethod());
            h.tvStatus.setText(o.getStatus());

            // Status colour
            int colour;
            switch (o.getStatus()) {
                case "Done":    colour = 0xFF2E7D32; break;
                case "Started": colour = 0xFFFF8F00; break;
                default:        colour = 0xFFE53935; break;
            }
            h.tvStatus.setTextColor(colour);

            StringBuilder sb = new StringBuilder();
            for (MenuItem item : o.getItems()) {
                sb.append(item.getName())
                  .append(" x").append(item.getQuantity())
                  .append(" — ₹").append(item.getPrice() * item.getQuantity())
                  .append("\n");
            }
            h.tvItems.setText(sb.toString().trim());
            h.tvTotal.setText("Total: ₹" + o.getFinalAmount());
        }

        @Override
        public int getItemCount() { return orders.size(); }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvOrderNum, tvCustomer, tvPayment, tvStatus, tvItems, tvTotal;
            VH(@NonNull View v) {
                super(v);
                tvOrderNum = v.findViewById(R.id.tvOrderNum);
                tvCustomer = v.findViewById(R.id.tvCustomerName);
                tvPayment  = v.findViewById(R.id.tvPaymentMethod);
                tvStatus   = v.findViewById(R.id.tvOrderStatus);
                tvItems    = v.findViewById(R.id.tvOrderItems);
                tvTotal    = v.findViewById(R.id.tvOrderTotal);
            }
        }
    }
}
