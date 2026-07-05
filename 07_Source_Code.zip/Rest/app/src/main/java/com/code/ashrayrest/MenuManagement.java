package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

public class MenuManagement extends AppCompatActivity {

    private static final String[] CATEGORIES = {
            "Starters", "Soup", "Main Course", "Dal", "Roti",
            "Rice", "Salads", "Desserts", "Beverages", "Chaat", "Thali", "Special"
    };

    private RecyclerView menuRecyclerView;
    private MenuManageAdapter adapter;
    private ArrayList<MenuItem> menuList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_management);
        WinInsets.applyWithBottomNav(this, R.id.bottomNavAdmin);

        menuRecyclerView = findViewById(R.id.menuRecyclerView);
        menuRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        menuList = CartData.menuList;

        adapter = new MenuManageAdapter(
                menuList,
                (item, position) -> {
                    menuList.remove(position);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(this, item.getName() + " deleted", Toast.LENGTH_SHORT).show();
                },
                (item, position) -> showEditMenuDialog(item, position)
        );

        menuRecyclerView.setAdapter(adapter);
        findViewById(R.id.btnAddMenu).setOnClickListener(v -> showAddMenuDialog());

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavAdmin);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class)); return true;
            } else if (id == R.id.nav_orders) {
                startActivity(new Intent(this, OrdersActivity.class)); return true;
            } else if (id == R.id.nav_menu) {
                return true;
            } else if (id == R.id.nav_chef) {
                startActivity(new Intent(this, page1.class)); return true;
            } else if (id == R.id.nav_feedback) {
                startActivity(new Intent(this, AdminFeedbackActivity.class)); return true;
            }
            return false;
        });
        bottomNav.setSelectedItemId(R.id.nav_menu);
    }

    private void showAddMenuDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_menu, null);
        setupSpinner(view);

        new AlertDialog.Builder(this)
                .setTitle("Add Menu Item")
                .setView(view)
                .setPositiveButton("Add", (dialog, which) -> {
                    MenuItem item = readFromDialog(view, null);
                    if (item != null) {
                        menuList.add(item);
                        adapter.notifyItemInserted(menuList.size() - 1);
                        Toast.makeText(this, "Item added", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditMenuDialog(MenuItem item, int position) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_menu, null);
        setupSpinner(view);

        // Pre-fill existing values
        ((TextInputEditText) view.findViewById(R.id.etMenuName)).setText(item.getName());
        ((TextInputEditText) view.findViewById(R.id.etMenuPrice)).setText(String.valueOf(item.getPrice()));
        ((TextInputEditText) view.findViewById(R.id.etMenuDescription)).setText(item.getDescription());
        ((TextInputEditText) view.findViewById(R.id.etMenuImageUrl)).setText(item.getImageUrl());

        Spinner spinner = view.findViewById(R.id.spinnerCategory);
        for (int i = 0; i < CATEGORIES.length; i++) {
            if (CATEGORIES[i].equals(item.getCategory())) {
                spinner.setSelection(i);
                break;
            }
        }

        new AlertDialog.Builder(this)
                .setTitle("Edit Menu Item")
                .setView(view)
                .setPositiveButton("Update", (dialog, which) -> {
                    MenuItem updated = readFromDialog(view, item);
                    if (updated != null) {
                        adapter.notifyItemChanged(position);
                        Toast.makeText(this, "Item updated", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void setupSpinner(View view) {
        Spinner spinner = view.findViewById(R.id.spinnerCategory);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, CATEGORIES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    /** Reads dialog fields; mutates existing item if provided, otherwise creates new. Returns null on validation failure. */
    private MenuItem readFromDialog(View view, MenuItem existing) {
        String name    = getText(view, R.id.etMenuName);
        String priceStr = getText(view, R.id.etMenuPrice);
        String desc    = getText(view, R.id.etMenuDescription);
        String imgUrl  = getText(view, R.id.etMenuImageUrl);
        String cat     = ((Spinner) view.findViewById(R.id.spinnerCategory))
                .getSelectedItem().toString();

        if (name.isEmpty()) {
            Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
            return null;
        }
        if (priceStr.isEmpty()) {
            Toast.makeText(this, "Price is required", Toast.LENGTH_SHORT).show();
            return null;
        }
        int price;
        try {
            price = Integer.parseInt(priceStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid price", Toast.LENGTH_SHORT).show();
            return null;
        }

        if (existing != null) {
            existing.setName(name);
            existing.setPrice(price);
            existing.setDescription(desc);
            existing.setImageUrl(imgUrl);
            existing.setCategory(cat);
            return existing;
        }
        return new MenuItem(name, price, desc, imgUrl, cat);
    }

    private String getText(View view, int id) {
        TextInputEditText et = view.findViewById(id);
        return et.getText() == null ? "" : et.getText().toString().trim();
    }
}
