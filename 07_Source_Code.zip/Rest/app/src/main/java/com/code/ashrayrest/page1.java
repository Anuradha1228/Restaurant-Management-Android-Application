package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class page1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page1);
        WinInsets.applyWithBottomNav(this, R.id.bottomNavAdmin);

        // Buttons
        Button btnAddChef = findViewById(R.id.btnAddChef);
        Button btnViewChefs = findViewById(R.id.btnViewChefs);
        Button btnRemoveChef = findViewById(R.id.btnRemoveChef);

        btnAddChef.setOnClickListener(v ->
                startActivity(new Intent(this, AddChefActivity.class)));

        btnViewChefs.setOnClickListener(v ->
                startActivity(new Intent(this, ViewChefsActivity.class)));

        btnRemoveChef.setOnClickListener(v ->
                startActivity(new Intent(this, RemoveChefActivity.class)));

        // Bottom Navigation
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavAdmin);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                return true;
            } else if (id == R.id.nav_orders) {
                startActivity(new Intent(this, OrdersActivity.class));
                return true;

            } else if (id == R.id.nav_menu) {
                startActivity(new Intent(this, MenuManagement.class));
                return true;

            } else if (id == R.id.nav_chef) {
                // You are already on this page, do nothing
                return true;

            } else if (id == R.id.nav_feedback) {
                startActivity(new Intent(this, AdminFeedbackActivity.class));
                return true;
            }

            return false;
        });

        // Highlight the active menu item
        bottomNav.setSelectedItemId(R.id.nav_chef);
    }
}