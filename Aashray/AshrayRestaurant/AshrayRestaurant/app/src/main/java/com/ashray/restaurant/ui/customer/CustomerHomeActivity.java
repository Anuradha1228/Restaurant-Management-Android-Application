package com.ashray.restaurant.ui.customer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.OfferAdapter;
import com.ashray.restaurant.adapters.PopularDishAdapter;
import com.ashray.restaurant.models.MenuItem;
import com.ashray.restaurant.models.Offer;
import com.ashray.restaurant.ui.auth.LoginActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Customer home screen showing welcome banner, offers, and popular dishes.
 */
public class CustomerHomeActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private RecyclerView rvOffers, rvPopularDishes;
    private List<Offer> offerList = new ArrayList<>();
    private List<MenuItem> popularList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_home);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_cart) {
                startActivity(new Intent(this, CartActivity.class));
                return true;
            } else if (item.getItemId() == R.id.action_logout) {
                mAuth.signOut();
                startActivity(new Intent(this, LoginActivity.class)
                    .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                return true;
            }
            return false;
        });

        // Load user name
        TextView tvUserName = findViewById(R.id.tvUserName);
        if (mAuth.getCurrentUser() != null) {
            db.collection("users").document(mAuth.getCurrentUser().getUid()).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        tvUserName.setText("Hello, " + doc.getString("name") + "!");
                    }
                });
        }

        // Setup offers RecyclerView (horizontal)
        rvOffers = findViewById(R.id.rvOffers);
        rvOffers.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvOffers.setAdapter(new OfferAdapter(offerList));

        // Setup popular dishes RecyclerView
        rvPopularDishes = findViewById(R.id.rvPopularDishes);
        rvPopularDishes.setLayoutManager(new LinearLayoutManager(this));
        rvPopularDishes.setAdapter(new PopularDishAdapter(popularList));

        loadOffers();
        loadPopularDishes();

        // Quick action buttons
        findViewById(R.id.btnMenu).setOnClickListener(v ->
            startActivity(new Intent(this, MenuActivity.class)));
        findViewById(R.id.btnBookTable).setOnClickListener(v ->
            startActivity(new Intent(this, TableBookingActivity.class)));
        findViewById(R.id.btnChatbot).setOnClickListener(v ->
            startActivity(new Intent(this, ChatbotActivity.class)));
    }

    private void loadOffers() {
        db.collection("offers").get().addOnSuccessListener(querySnapshot -> {
            offerList.clear();
            for (QueryDocumentSnapshot doc : querySnapshot) {
                Offer offer = doc.toObject(Offer.class);
                offer.setId(doc.getId());
                offerList.add(offer);
            }
            rvOffers.getAdapter().notifyDataSetChanged();
        });
    }

    private void loadPopularDishes() {
        db.collection("menu").whereEqualTo("popular", true).get()
            .addOnSuccessListener(querySnapshot -> {
                popularList.clear();
                for (QueryDocumentSnapshot doc : querySnapshot) {
                    MenuItem item = doc.toObject(MenuItem.class);
                    item.setId(doc.getId());
                    popularList.add(item);
                }
                rvPopularDishes.getAdapter().notifyDataSetChanged();
            });
    }
}
