package com.code.ashrayrest;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class ManageOffersActivity extends AppCompatActivity {

    private TextInputEditText etOfferTitle, etOfferDesc, etOfferDiscount;
    private LinearLayout offersContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_offers);
        WinInsets.apply(this);

        etOfferTitle    = findViewById(R.id.etOfferTitle);
        etOfferDesc     = findViewById(R.id.etOfferDesc);
        etOfferDiscount = findViewById(R.id.etOfferDiscount);
        offersContainer = findViewById(R.id.offersContainer);

        findViewById(R.id.btnAddOffer).setOnClickListener(v -> addOffer());

        displayOffers();
    }

    private void addOffer() {
        String title    = etOfferTitle.getText().toString().trim();
        String desc     = etOfferDesc.getText().toString().trim();
        String discStr  = etOfferDiscount.getText().toString().trim();

        if (title.isEmpty()) {
            etOfferTitle.setError("Enter offer title");
            return;
        }

        int discount = 0;
        if (!discStr.isEmpty()) {
            try {
                discount = Integer.parseInt(discStr);
                if (discount < 0 || discount > 99) {
                    etOfferDiscount.setError("Enter 0–99");
                    return;
                }
            } catch (NumberFormatException e) {
                etOfferDiscount.setError("Invalid number");
                return;
            }
        }

        OffersData.addOffer(this, title, desc, discount);

        etOfferTitle.setText("");
        etOfferDesc.setText("");
        etOfferDiscount.setText("");

        Toast.makeText(this, "Offer added", Toast.LENGTH_SHORT).show();
        refreshOffers();
    }

    private void displayOffers() {
        offersContainer.removeAllViews();
        List<Offer> offers = OffersData.getOffers(this);

        if (offers.isEmpty()) {
            TextView tv = new TextView(this);
            tv.setText("No offers yet.");
            tv.setTextColor(Color.parseColor("#888888"));
            tv.setPadding(16, 16, 16, 16);
            offersContainer.addView(tv);
            return;
        }

        for (int i = 0; i < offers.size(); i++) {
            offersContainer.addView(buildOfferCard(offers.get(i), i));
        }
    }

    private LinearLayout buildOfferCard(Offer offer, int index) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(32, 28, 32, 20);
        card.setBackgroundResource(R.drawable.feedback_card_bg);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 20);
        card.setLayoutParams(params);

        // Title row
        LinearLayout titleRow = new LinearLayout(this);
        titleRow.setOrientation(LinearLayout.HORIZONTAL);
        titleRow.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView tvTitle = new TextView(this);
        tvTitle.setText(offer.getTitle());
        tvTitle.setTextSize(16f);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(Color.parseColor("#1E293B"));
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        tvTitle.setLayoutParams(titleParams);

        // Discount badge
        if (offer.getDiscountPercent() > 0) {
            TextView tvDiscount = new TextView(this);
            tvDiscount.setText(offer.getDiscountPercent() + "% OFF");
            tvDiscount.setTextColor(Color.WHITE);
            tvDiscount.setTextSize(12f);
            tvDiscount.setPadding(16, 6, 16, 6);
            tvDiscount.setBackgroundColor(Color.parseColor("#FF6B35"));
            titleRow.addView(tvTitle);
            titleRow.addView(tvDiscount);
        } else {
            titleRow.addView(tvTitle);
        }
        card.addView(titleRow);

        // Description
        if (!offer.getDescription().isEmpty()) {
            TextView tvDesc = new TextView(this);
            tvDesc.setText(offer.getDescription());
            tvDesc.setTextColor(Color.parseColor("#64748B"));
            tvDesc.setTextSize(13f);
            LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            descParams.setMargins(0, 8, 0, 0);
            tvDesc.setLayoutParams(descParams);
            card.addView(tvDesc);
        }

        // Remove button
        Button btnRemove = new Button(this);
        btnRemove.setText("Remove");
        btnRemove.setTextColor(Color.parseColor("#DC2626"));
        btnRemove.setBackgroundColor(Color.parseColor("#FFF0F0"));
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        btnParams.setMargins(0, 16, 0, 0);
        btnRemove.setLayoutParams(btnParams);
        btnRemove.setOnClickListener(v -> {
            OffersData.removeOffer(this, index);
            refreshOffers();
        });
        card.addView(btnRemove);

        return card;
    }

    private void refreshOffers() {
        displayOffers();
    }
}
