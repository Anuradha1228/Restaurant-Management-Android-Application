package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class roti extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addRoti, addButterRoti, addNaan, addButterNaan, addKulcha, addButterKulcha,
            addWheatRoti, addButterWheatRoti, addWheatParatha, addButterWheatParatha,
            addWheatKulcha, addButterWheatKulcha, addParatha, addAlooButterParatha,
            addPaneerParatha, addMasalaKulcha, addGarlicNaan, addButterGarlicNaan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_roti);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount    = findViewById(R.id.itemsCount);
        totalAmount   = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addRoti              = findViewById(R.id.addRoti);
        addButterRoti        = findViewById(R.id.addButterRoti);
        addNaan              = findViewById(R.id.addNaan);
        addButterNaan        = findViewById(R.id.addButterNaan);
        addKulcha            = findViewById(R.id.addKulcha);
        addButterKulcha      = findViewById(R.id.addButterKulcha);
        addWheatRoti         = findViewById(R.id.addWheatRoti);
        addButterWheatRoti   = findViewById(R.id.addButterWheatRoti);
        addWheatParatha      = findViewById(R.id.addWheatParatha);
        addButterWheatParatha = findViewById(R.id.addButterWheatParatha);
        addWheatKulcha       = findViewById(R.id.addWheatKulcha);
        addButterWheatKulcha = findViewById(R.id.addButterWheatKulcha);
        addParatha           = findViewById(R.id.addParatha);
        addAlooButterParatha = findViewById(R.id.addAlooButterParatha);
        addPaneerParatha     = findViewById(R.id.addPaneerParatha);
        addMasalaKulcha      = findViewById(R.id.addMasalaKulcha);
        addGarlicNaan        = findViewById(R.id.addGarlicNaan);
        addButterGarlicNaan  = findViewById(R.id.addButterGarlicNaan);

        addRoti.setOnClickListener(v              -> addItem("Roti", 20, R.drawable.bread));
        addButterRoti.setOnClickListener(v        -> addItem("Butter Roti", 30, R.drawable.bread));
        addNaan.setOnClickListener(v              -> addItem("Naan", 45, R.drawable.naan));
        addButterNaan.setOnClickListener(v        -> addItem("Butter Naan", 60, R.drawable.naan));
        addKulcha.setOnClickListener(v            -> addItem("Kulcha", 35, R.drawable.img_1));
        addButterKulcha.setOnClickListener(v      -> addItem("Butter Kulcha", 45, R.drawable.img_1));
        addWheatRoti.setOnClickListener(v         -> addItem("Wheat Roti", 30, R.drawable.wheat_roti));
        addButterWheatRoti.setOnClickListener(v   -> addItem("Butter Wheat Roti", 40, R.drawable.wheat_roti));
        addWheatParatha.setOnClickListener(v      -> addItem("Wheat Paratha", 60, R.drawable.wheat_paratha));
        addButterWheatParatha.setOnClickListener(v -> addItem("Butter Wheat Paratha", 70, R.drawable.wheat_paratha));
        addWheatKulcha.setOnClickListener(v       -> addItem("Wheat Kulcha", 50, R.drawable.wheat_kulcha));
        addButterWheatKulcha.setOnClickListener(v -> addItem("Butter Wheat Kulcha", 60, R.drawable.wheat_kulcha));
        addParatha.setOnClickListener(v           -> addItem("Paratha", 60, R.drawable.paratha));
        addAlooButterParatha.setOnClickListener(v -> addItem("Aloo Butter Paratha", 130, R.drawable.aloo_butter_paratha));
        addPaneerParatha.setOnClickListener(v     -> addItem("Paneer Paratha", 140, R.drawable.aloo_butter_paratha));
        addMasalaKulcha.setOnClickListener(v      -> addItem("Masala Kulcha", 90, R.drawable.img_1));
        addGarlicNaan.setOnClickListener(v        -> addItem("Garlic Naan", 90, R.drawable.garlic_naan));
        addButterGarlicNaan.setOnClickListener(v  -> addItem("Butter Garlic Naan", 100, R.drawable.garlic_naan));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(roti.this, CartActivity.class)));

        updateCartSummary();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartSummary();
    }

    private void addItem(String name, int price, int imageResId) {
        CartData.addItem(name, price, imageResId);
        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
        updateCartSummary();
    }

    private void updateCartSummary() {
        itemsCount.setText("Items: " + CartData.cartList.size());
        totalAmount.setText("Total: ₹" + CartData.getTotalAmount());
    }
}
