package com.ashray.restaurant.ui.customer;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.TableAdapter;
import com.ashray.restaurant.models.TableInfo;
import com.ashray.restaurant.utils.CartManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Visual table booking with green (available) and red (booked) indicators.
 */
public class TableBookingActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private List<TableInfo> tables = new ArrayList<>();
    private TableAdapter adapter;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_table_booking);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rvTables = findViewById(R.id.rvTables);
        rvTables.setLayoutManager(new GridLayoutManager(this, 3));
        adapter = new TableAdapter(tables, position -> {
            if (tables.get(position).isAvailable()) {
                selectedPosition = position;
                adapter.setSelectedPosition(position);
            } else {
                Toast.makeText(this, "This table is already booked", Toast.LENGTH_SHORT).show();
            }
        });
        rvTables.setAdapter(adapter);

        loadTables();

        findViewById(R.id.btnBookTable).setOnClickListener(v -> bookTable());
    }

    private void loadTables() {
        db.collection("tables").orderBy("tableNumber").get()
            .addOnSuccessListener(querySnapshot -> {
                tables.clear();
                for (QueryDocumentSnapshot doc : querySnapshot) {
                    TableInfo table = doc.toObject(TableInfo.class);
                    table.setId(doc.getId());
                    tables.add(table);
                }
                adapter.notifyDataSetChanged();
            });
    }

    private void bookTable() {
        if (selectedPosition < 0) {
            Toast.makeText(this, "Please select a table", Toast.LENGTH_SHORT).show();
            return;
        }

        TableInfo selected = tables.get(selectedPosition);
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        db.collection("tables").document(selected.getId())
            .update("available", false, "bookedBy", uid)
            .addOnSuccessListener(aVoid -> {
                CartManager.getInstance().setSelectedTable(selected.getTableNumber());
                Toast.makeText(this, "Table " + selected.getTableNumber() + " booked!", Toast.LENGTH_SHORT).show();
                finish();
            })
            .addOnFailureListener(e ->
                Toast.makeText(this, "Booking failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
