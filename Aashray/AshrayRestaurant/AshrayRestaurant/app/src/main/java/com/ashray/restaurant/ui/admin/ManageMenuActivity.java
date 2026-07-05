package com.ashray.restaurant.ui.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.AdminMenuAdapter;
import com.ashray.restaurant.models.MenuItem;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Admin screen to manage menu items (CRUD operations).
 */
public class ManageMenuActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private AdminMenuAdapter adapter;
    private List<MenuItem> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_menu);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvMenuItems);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AdminMenuAdapter(items,
            // Edit callback
            position -> {
                Intent intent = new Intent(this, AddEditMenuItemActivity.class);
                intent.putExtra("itemId", items.get(position).getId());
                startActivity(intent);
            },
            // Delete callback
            position -> {
                new AlertDialog.Builder(this)
                    .setTitle("Delete Item")
                    .setMessage("Are you sure you want to delete " + items.get(position).getName() + "?")
                    .setPositiveButton("Delete", (d, w) -> deleteItem(items.get(position).getId()))
                    .setNegativeButton("Cancel", null)
                    .show();
            }
        );
        rv.setAdapter(adapter);

        findViewById(R.id.fabAddItem).setOnClickListener(v ->
            startActivity(new Intent(this, AddEditMenuItemActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadItems();
    }

    private void loadItems() {
        db.collection("menu").get().addOnSuccessListener(snap -> {
            items.clear();
            for (QueryDocumentSnapshot doc : snap) {
                MenuItem item = doc.toObject(MenuItem.class);
                item.setId(doc.getId());
                items.add(item);
            }
            adapter.notifyDataSetChanged();
        });
    }

    private void deleteItem(String id) {
        db.collection("menu").document(id).delete()
            .addOnSuccessListener(v -> {
                Toast.makeText(this, "Item deleted", Toast.LENGTH_SHORT).show();
                loadItems();
            });
    }
}
