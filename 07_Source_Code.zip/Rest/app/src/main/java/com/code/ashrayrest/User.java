package com.code.ashrayrest;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class User extends AppCompatActivity {

    private LinearLayout offersContainer;
    private TextView tvOffersLabel, tvNoOffers;
    private View rootView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);
        WinInsets.applyWithBottomNav(this, R.id.bottomNav);

        rootView       = findViewById(android.R.id.content);
        offersContainer = findViewById(R.id.offersContainer);
        tvOffersLabel   = findViewById(R.id.tvOffersLabel);
        tvNoOffers      = findViewById(R.id.tvNoOffers);

        // Quick navigation cards
        findViewById(R.id.cardBrowseMenu).setOnClickListener(v ->
                startActivity(new Intent(this, menu1.class)));
        findViewById(R.id.cardBookTable).setOnClickListener(v ->
                startActivity(new Intent(this, TableActivity.class)));

        findViewById(R.id.btnLogout).setOnClickListener(v -> confirmLogout());
        findViewById(R.id.fabChatbot).setOnClickListener(v ->
                startActivity(new Intent(this, ChatbotActivity.class)));

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_table) {
                startActivity(new Intent(this, TableActivity.class));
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

    @Override
    protected void onResume() {
        super.onResume();
        loadOffers();
        checkChefNotification();
    }

    private void loadOffers() {
        offersContainer.removeAllViews();
        List<Offer> offers = OffersData.getOffers(this);

        if (offers.isEmpty()) {
            tvOffersLabel.setVisibility(View.GONE);
            tvNoOffers.setVisibility(View.VISIBLE);
            return;
        }

        tvOffersLabel.setVisibility(View.VISIBLE);
        tvNoOffers.setVisibility(View.GONE);

        for (Offer offer : offers) {
            offersContainer.addView(buildOfferCard(offer));
        }
    }

    private MaterialCardView buildOfferCard(Offer offer) {
        MaterialCardView card = new MaterialCardView(this);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        int dp12 = dp(12);
        cardParams.setMargins(0, 0, 0, dp12);
        card.setLayoutParams(cardParams);
        card.setRadius(dp(16));
        card.setCardElevation(dp(3));
        card.setCardBackgroundColor(Color.WHITE);
        card.setStrokeWidth(0);

        LinearLayout inner = new LinearLayout(this);
        inner.setOrientation(LinearLayout.VERTICAL);
        inner.setPadding(dp(18), dp(16), dp(18), dp(16));
        inner.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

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
        titleRow.addView(tvTitle);

        if (offer.getDiscountPercent() > 0) {
            TextView tvDisc = new TextView(this);
            tvDisc.setText(offer.getDiscountPercent() + "% OFF");
            tvDisc.setTextColor(Color.WHITE);
            tvDisc.setTextSize(12f);
            tvDisc.setTypeface(null, android.graphics.Typeface.BOLD);
            tvDisc.setPadding(dp(12), dp(6), dp(12), dp(6));
            android.graphics.drawable.GradientDrawable badge = new android.graphics.drawable.GradientDrawable();
            badge.setColor(Color.parseColor("#FF6B35"));
            badge.setCornerRadius(dp(20));
            tvDisc.setBackground(badge);
            titleRow.addView(tvDisc);
        }
        inner.addView(titleRow);

        if (!offer.getDescription().isEmpty()) {
            TextView tvDesc = new TextView(this);
            tvDesc.setText(offer.getDescription());
            tvDesc.setTextColor(Color.parseColor("#64748B"));
            tvDesc.setTextSize(13f);
            LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            descParams.setMargins(0, dp(6), 0, 0);
            tvDesc.setLayoutParams(descParams);
            inner.addView(tvDesc);
        }

        card.addView(inner);
        return card;
    }

    private void checkChefNotification() {
        String name = getSharedPreferences("user_session", MODE_PRIVATE)
                .getString("name", null);
        if (name == null) return;
        String msg = NotificationData.getNotification(this, name);
        if (msg != null) {
            NotificationData.clearNotification(this, name);
            Snackbar.make(rootView, msg, Snackbar.LENGTH_LONG).show();
        }
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (d, w) -> {
                    getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply();
                    CartData.clearCart();
                    Intent intent = new Intent(this, customer_login.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
