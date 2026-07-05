package com.ashray.restaurant.ui.chef;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.ChefOrderAdapter;
import com.ashray.restaurant.models.Order;
import com.ashray.restaurant.ui.auth.LoginActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Chef dashboard showing real-time incoming orders.
 * Chef can mark orders as completed, triggering customer notification.
 */
public class ChefDashboardActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private RecyclerView rvOrders;
    private ChefOrderAdapter adapter;
    private List<Order> orders = new ArrayList<>();
    private ListenerRegistration orderListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef_dashboard);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_chat) {
                startActivity(new Intent(this, ChefChatActivity.class));
                return true;
            } else if (item.getItemId() == R.id.action_logout) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(this, LoginActivity.class)
                    .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                return true;
            }
            return false;
        });

        rvOrders = findViewById(R.id.rvOrders);
        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ChefOrderAdapter(orders, this::markOrderCompleted);
        rvOrders.setAdapter(adapter);

        listenForOrders();
    }

    /**
     * Real-time listener for incoming orders.
     */
    private void listenForOrders() {
        orderListener = db.collection("orders")
            .orderBy("timestamp")
            .addSnapshotListener((querySnapshot, error) -> {
                if (error != null) {
                    Toast.makeText(this, "Error loading orders", Toast.LENGTH_SHORT).show();
                    return;
                }
                orders.clear();
                for (QueryDocumentSnapshot doc : querySnapshot) {
                    Order order = doc.toObject(Order.class);
                    order.setId(doc.getId());
                    orders.add(order);
                }
                adapter.notifyDataSetChanged();
            });
    }

    private void markOrderCompleted(String orderId) {
        db.collection("orders").document(orderId)
            .update("status", "completed")
            .addOnSuccessListener(aVoid -> {
                Toast.makeText(this, "Order marked as completed!", Toast.LENGTH_SHORT).show();
                // In production, send FCM notification to customer here
            })
            .addOnFailureListener(e ->
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (orderListener != null) orderListener.remove();
    }
}
