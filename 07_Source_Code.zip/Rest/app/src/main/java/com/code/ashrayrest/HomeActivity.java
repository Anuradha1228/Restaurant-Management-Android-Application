package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;

    private TextView tvTotalOrders, tvTotalChefs, tvBookedTables, tvAvailableTables;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        WinInsets.applyWithBottomNav(this, R.id.bottomNavAdmin);

        tvTotalOrders    = findViewById(R.id.tvTotalOrders);
        tvTotalChefs     = findViewById(R.id.tvTotalChefs);
        tvBookedTables   = findViewById(R.id.tvBookedTables);
        tvAvailableTables = findViewById(R.id.tvAvailableTables);

        findViewById(R.id.btnLogout).setOnClickListener(v -> confirmLogout());
        findViewById(R.id.fabChatbot).setOnClickListener(v ->
                startActivity(new Intent(this, ChatbotActivity.class)));
        findViewById(R.id.btnManageOffers).setOnClickListener(v ->
                startActivity(new Intent(this, ManageOffersActivity.class)));
        findViewById(R.id.btnSalesDashboard).setOnClickListener(v ->
                startActivity(new Intent(this, SalesDashboardActivity.class)));

        bottomNav = findViewById(R.id.bottomNavAdmin);
        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_orders) {
                startActivity(new Intent(this, OrdersActivity.class));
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

    @Override
    protected void onResume() {
        super.onResume();
        refreshStats();
    }

    private void refreshStats() {
        int orderCount  = OrderData.getAllOrders().size();
        int chefCount   = ChefData.getAllChefs(this).size();
        int bookedCount = TableData.getBookedCount(this);
        int totalTables = 19; // 6+5+4+4 tables defined in TableActivity
        int available   = totalTables - bookedCount;

        tvTotalOrders.setText(String.valueOf(orderCount));
        tvTotalChefs.setText(String.valueOf(chefCount));
        tvBookedTables.setText(String.valueOf(bookedCount));
        tvAvailableTables.setText(String.valueOf(available));
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (d, w) -> {
                    getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply();
                    Intent intent = new Intent(this, customer_login.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
