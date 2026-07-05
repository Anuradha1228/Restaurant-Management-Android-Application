package com.ashray.restaurant.ui.customer;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.MenuAdapter;
import com.ashray.restaurant.models.MenuItem;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays all menu items with search, quantity controls, and special instructions.
 */
public class MenuActivity extends AppCompatActivity {

    private RecyclerView rvMenu;
    private MenuAdapter adapter;
    private List<MenuItem> menuItems = new ArrayList<>();
    private List<MenuItem> filteredItems = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        rvMenu = findViewById(R.id.rvMenu);
        rvMenu.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MenuAdapter(filteredItems);
        rvMenu.setAdapter(adapter);

        // Search functionality
        TextInputEditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMenu(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        findViewById(R.id.btnViewCart).setOnClickListener(v ->
            startActivity(new Intent(this, CartActivity.class)));

        loadMenu();
    }

    private void loadMenu() {
        db.collection("menu").get().addOnSuccessListener(querySnapshot -> {
            menuItems.clear();
            for (QueryDocumentSnapshot doc : querySnapshot) {
                MenuItem item = doc.toObject(MenuItem.class);
                item.setId(doc.getId());
                menuItems.add(item);
            }
            filteredItems.clear();
            filteredItems.addAll(menuItems);
            adapter.notifyDataSetChanged();
        });
    }

    private void filterMenu(String query) {
        filteredItems.clear();
        if (query.isEmpty()) {
            filteredItems.addAll(menuItems);
        } else {
            for (MenuItem item : menuItems) {
                if (item.getName().toLowerCase().contains(query.toLowerCase()) ||
                    item.getCategory().toLowerCase().contains(query.toLowerCase())) {
                    filteredItems.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
