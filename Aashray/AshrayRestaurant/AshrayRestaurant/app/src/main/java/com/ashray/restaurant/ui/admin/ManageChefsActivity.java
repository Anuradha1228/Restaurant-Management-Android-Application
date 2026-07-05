package com.ashray.restaurant.ui.admin;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.User;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/**
 * Admin screen to manage chef accounts.
 */
public class ManageChefsActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private List<User> chefs = new ArrayList<>();
    private ChefListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_chefs);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ChefListAdapter();
        rv.setAdapter(adapter);

        loadChefs();
    }

    private void loadChefs() {
        db.collection("users").whereEqualTo("role", "chef").get()
            .addOnSuccessListener(snap -> {
                chefs.clear();
                for (QueryDocumentSnapshot doc : snap) {
                    User user = doc.toObject(User.class);
                    chefs.add(user);
                }
                adapter.notifyDataSetChanged();
            });
    }

    // Simple inline adapter for chef list
    class ChefListAdapter extends Adapter<ChefListAdapter.VH> {
        class VH extends ViewHolder {
            TextView tvName, tvEmail;
            VH(View v) {
                super(v);
                tvName = v.findViewById(android.R.id.text1);
                tvEmail = v.findViewById(android.R.id.text2);
            }
        }

        @NonNull @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            User chef = chefs.get(position);
            holder.tvName.setText(chef.getName());
            holder.tvEmail.setText(chef.getEmail());
            holder.itemView.setOnLongClickListener(v -> {
                new AlertDialog.Builder(ManageChefsActivity.this)
                    .setTitle("Remove Chef")
                    .setMessage("Remove " + chef.getName() + "?")
                    .setPositiveButton("Remove", (d, w) -> {
                        db.collection("users").document(chef.getUid()).delete()
                            .addOnSuccessListener(aVoid -> loadChefs());
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
                return true;
            });
        }

        @Override public int getItemCount() { return chefs.size(); }
    }
}
