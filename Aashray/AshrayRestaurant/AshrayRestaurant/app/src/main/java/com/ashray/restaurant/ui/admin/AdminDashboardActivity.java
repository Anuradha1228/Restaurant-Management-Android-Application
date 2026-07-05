package com.ashray.restaurant.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.ashray.restaurant.R;
import com.ashray.restaurant.ui.auth.LoginActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

/**
 * Admin dashboard with analytics and management options.
 */
public class AdminDashboardActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private TextView tvTotalOrders, tvRevenue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_logout) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(this, LoginActivity.class)
                    .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                return true;
            }
            return false;
        });

        tvTotalOrders = findViewById(R.id.tvTotalOrders);
        tvRevenue = findViewById(R.id.tvRevenue);

        loadAnalytics();

        // Navigation buttons
        findViewById(R.id.btnManageMenu).setOnClickListener(v ->
            startActivity(new Intent(this, ManageMenuActivity.class)));
        findViewById(R.id.btnManageOffers).setOnClickListener(v ->
            startActivity(new Intent(this, ManageOffersActivity.class)));
        findViewById(R.id.btnManageTables).setOnClickListener(v ->
            startActivity(new Intent(this, ManageTablesActivity.class)));
        findViewById(R.id.btnViewFeedback).setOnClickListener(v ->
            startActivity(new Intent(this, ViewFeedbackActivity.class)));
        findViewById(R.id.btnManageChefs).setOnClickListener(v ->
            startActivity(new Intent(this, ManageChefsActivity.class)));
        findViewById(R.id.btnChat).setOnClickListener(v ->
            startActivity(new Intent(this, AdminChatActivity.class)));
    }

    private void loadAnalytics() {
        db.collection("orders").get().addOnSuccessListener(snap -> {
            int count = snap.size();
            double revenue = 0;
            for (QueryDocumentSnapshot doc : snap) {
                Double amount = doc.getDouble("totalAmount");
                if (amount != null) revenue += amount;
            }
            tvTotalOrders.setText(String.valueOf(count));
            tvRevenue.setText(String.format("₹%.0f", revenue));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAnalytics();
    }
}
