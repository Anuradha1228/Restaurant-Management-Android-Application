package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class TableActivity extends AppCompatActivity {

    private final String[] tablePrefixes = {
            "tableSmall", "tableMedium", "tableLarge", "tableExtraLarge"
    };

    private final int[] tableCounts = {6, 5, 4, 4};

    private TextView tvBookedCount, tvAvailableCount;
    private BottomNavigationView bottomNav;
    private boolean bookingInProgress = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_table);
        WinInsets.applyWithBottomNav(this, R.id.bottomNav);

        initViews();
        setupBottomNav();
        setupAllTables();
        updateTableCounts();
    }

    @Override
    protected void onResume() {
        super.onResume();
        setupAllTables();
        updateTableCounts();
    }

    private void initViews() {
        tvBookedCount = findViewById(R.id.tvBookedCount);
        tvAvailableCount = findViewById(R.id.tvAvailableCount);
        bottomNav = findViewById(R.id.bottomNav);
    }

    private void setupBottomNav() {
        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, User.class));
                return true;

            } else if (id == R.id.nav_table) {
                return true;

            } else if (id == R.id.nav_menu) {
                startActivity(new Intent(this, menu1.class));
                return true;

            } else if (id == R.id.nav_cart) {
                startActivity(new Intent(this, CartActivity.class));
                return true;
            }

            return false;
        });
    }

    private void setupAllTables() {

        for (int i = 0; i < tablePrefixes.length; i++) {
            String prefix = tablePrefixes[i];
            int count = tableCounts[i];

            for (int j = 1; j <= count; j++) {

                int tableId = getResources().getIdentifier(
                        prefix + j, "id", getPackageName());

                if (tableId != 0) {
                    setupTable(tableId);
                }
            }
        }
    }

    private void setupTable(int tableId) {

        LinearLayout tableLayout = findViewById(tableId);
        if (tableLayout == null) return;

        String tableName = getResources().getResourceEntryName(tableId);

        if (TableData.isBooked(this, tableName)) {
            tableLayout.setBackgroundResource(R.drawable.table_booked);
        } else {
            tableLayout.setBackgroundResource(R.drawable.table_available);
        }

        tableLayout.setOnClickListener(v -> {
            if (bookingInProgress) return;

            if (TableData.isBooked(this, tableName)) {
                new androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle("Table Already Booked")
                        .setMessage("This table is currently occupied. Release it?")
                        .setPositiveButton("Release", (d, w) -> {
                            TableData.unbookTable(this, tableName);
                            tableLayout.setBackgroundResource(R.drawable.table_available);
                            Toast.makeText(this, "Table Released", Toast.LENGTH_SHORT).show();
                            updateTableCounts();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            } else {
                bookingInProgress = true;
                TableData.bookTable(this, tableName);
                tableLayout.setBackgroundResource(R.drawable.table_booked);
                Toast.makeText(this, "Table Booked", Toast.LENGTH_SHORT).show();
                updateTableCounts();
                String tableNo = tableName.replaceAll("[^0-9]", "");
                openMenu(tableNo, tableName);
                tableLayout.postDelayed(() -> bookingInProgress = false, 1000);
            }
        });

        tableLayout.setOnLongClickListener(v -> {
            if (TableData.isBooked(this, tableName)) {
                TableData.unbookTable(this, tableName);
                tableLayout.setBackgroundResource(R.drawable.table_available);
                Toast.makeText(this, "Table Released", Toast.LENGTH_SHORT).show();
                updateTableCounts();
            }
            return true;
        });
    }

    private void updateTableCounts() {

        int booked = TableData.getBookedCount(this);

        int total = 0;
        for (int count : tableCounts) total += count;

        int available = total - booked;

        tvBookedCount.setText(String.valueOf(booked));
        tvAvailableCount.setText(String.valueOf(available));
    }

    private void openMenu(String tableNo, String tableId) {
        Intent intent = new Intent(this, menu1.class);
        intent.putExtra("tableNo", tableNo);
        intent.putExtra("tableId", tableId);
        startActivity(intent);
    }
}