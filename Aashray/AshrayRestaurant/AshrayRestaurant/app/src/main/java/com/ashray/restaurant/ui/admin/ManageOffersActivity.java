package com.ashray.restaurant.ui.admin;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.Offer;
import com.ashray.restaurant.adapters.OfferAdapter;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Admin screen to manage offers and discounts.
 */
public class ManageOffersActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private List<Offer> offers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_offers);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new OfferAdapter(offers));

        loadOffers();

        findViewById(R.id.fabAdd).setOnClickListener(v -> {
            // Add new offer - would show a dialog in full implementation
            Offer offer = new Offer("New Offer", "Description here", "10% OFF");
            db.collection("offers").add(offer).addOnSuccessListener(ref -> loadOffers());
        });
    }

    private void loadOffers() {
        db.collection("offers").get().addOnSuccessListener(snap -> {
            offers.clear();
            for (QueryDocumentSnapshot doc : snap) {
                Offer o = doc.toObject(Offer.class);
                o.setId(doc.getId());
                offers.add(o);
            }
            // Notify adapter
        });
    }
}
