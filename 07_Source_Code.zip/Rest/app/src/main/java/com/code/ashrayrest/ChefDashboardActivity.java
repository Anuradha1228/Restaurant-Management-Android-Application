package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ChefDashboardActivity extends AppCompatActivity {

    private RecyclerView ordersRecyclerView;
    private ChefOrdersAdapter adapter;
    private ArrayList<Order> orders;

    private TextView tvTotalCount, tvPendingCount, tvDoneCount;
    private View tvNoOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef_dashboard);
        WinInsets.apply(this);

        tvTotalCount   = findViewById(R.id.tvTotalCount);
        tvPendingCount = findViewById(R.id.tvPendingCount);
        tvDoneCount    = findViewById(R.id.tvDoneCount);
        tvNoOrders     = findViewById(R.id.tvNoOrders);

        ordersRecyclerView = findViewById(R.id.ordersRecyclerView);
        ordersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        orders = new ArrayList<>(OrderData.getAllOrders());

        adapter = new ChefOrdersAdapter(orders, new ChefOrdersAdapter.OnOrderActionListener() {
            @Override
            public void onStartOrder(int position) {
                Order order = orders.get(position);
                order.setStatus("Started");
                adapter.notifyItemChanged(position);
                updateStats();
                NotificationData.postNotification(
                        ChefDashboardActivity.this,
                        order.getCustomerName(),
                        "Your order is being prepared by the chef!");
            }

            @Override
            public void onDoneOrder(int position) {
                Order order = orders.get(position);
                order.setStatus("Done");
                adapter.notifyItemChanged(position);
                updateStats();
            }
        });

        ordersRecyclerView.setAdapter(adapter);

        findViewById(R.id.btnChefLogout).setOnClickListener(v -> confirmLogout());
        findViewById(R.id.btnChefOffers).setOnClickListener(v ->
                startActivity(new Intent(this, ManageOffersActivity.class)));
        findViewById(R.id.btnChefFeedback).setOnClickListener(v ->
                startActivity(new Intent(this, ChefFeedbackActivity.class)));

        updateStats();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh list when returning from Done screen
        orders.clear();
        orders.addAll(OrderData.getAllOrders());
        adapter.notifyDataSetChanged();
        updateStats();
    }

    private void updateStats() {
        int total   = orders.size();
        int done    = 0;
        int pending = 0;
        for (Order o : orders) {
            if ("Done".equals(o.getStatus())) done++;
            else pending++;
        }
        tvTotalCount.setText(String.valueOf(total));
        tvPendingCount.setText(String.valueOf(pending));
        tvDoneCount.setText(String.valueOf(done));

        tvNoOrders.setVisibility(total == 0 ? View.VISIBLE : View.GONE);
        ordersRecyclerView.setVisibility(total == 0 ? View.GONE : View.VISIBLE);
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Exit the kitchen dashboard?")
                .setPositiveButton("Logout", (d, w) -> {
                    Intent intent = new Intent(this, customer_login.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
