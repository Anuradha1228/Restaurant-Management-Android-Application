package com.ashray.restaurant.ui.admin;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.TableAdapter;
import com.ashray.restaurant.models.TableInfo;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Admin screen to manage table availability.
 */
public class ManageTablesActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private List<TableInfo> tables = new ArrayList<>();
    private TableAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_tables);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvItems);
        rv.setLayoutManager(new GridLayoutManager(this, 3));
        adapter = new TableAdapter(tables, position -> {
            // Toggle table availability
            TableInfo table = tables.get(position);
            db.collection("tables").document(table.getId())
                .update("available", !table.isAvailable())
                .addOnSuccessListener(v -> loadTables());
        });
        rv.setAdapter(adapter);

        loadTables();

        findViewById(R.id.fabAdd).setOnClickListener(v -> {
            int nextNum = tables.size() + 1;
            TableInfo newTable = new TableInfo(nextNum, 4, true);
            db.collection("tables").add(newTable).addOnSuccessListener(ref -> loadTables());
        });
    }

    private void loadTables() {
        db.collection("tables").orderBy("tableNumber").get().addOnSuccessListener(snap -> {
            tables.clear();
            for (QueryDocumentSnapshot doc : snap) {
                TableInfo t = doc.toObject(TableInfo.class);
                t.setId(doc.getId());
                tables.add(t);
            }
            adapter.notifyDataSetChanged();
        });
    }
}
