package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class soup extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addTomatoSoup, addVegSweetCornSoup, addPlainSweetCornSoup,
            addVegManchawSoup, addNoodlesSoup, addHotSourSoup,
            addVegClearSoup, addPalakSoup, addMashroomSoup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soup);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount    = findViewById(R.id.itemsCount);
        totalAmount   = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addTomatoSoup         = findViewById(R.id.addTomatoSoup);
        addVegSweetCornSoup   = findViewById(R.id.addVegSweetCornSoup);
        addPlainSweetCornSoup = findViewById(R.id.addPlainSweetCornSoup);
        addVegManchawSoup     = findViewById(R.id.addVegManchawSoup);
        addNoodlesSoup        = findViewById(R.id.addNoodlesSoup);
        addHotSourSoup        = findViewById(R.id.addHotSourSoup);
        addVegClearSoup       = findViewById(R.id.addVegClearSoup);
        addPalakSoup          = findViewById(R.id.addPalakSoup);
        addMashroomSoup       = findViewById(R.id.addMashroomSoup);

        addTomatoSoup.setOnClickListener(v         -> addItem("Tomato Soup", 110, R.drawable.tomato_soup));
        addVegSweetCornSoup.setOnClickListener(v   -> addItem("Veg Sweet Corn Soup", 120, R.drawable.veg_sweet_corn_soup));
        addPlainSweetCornSoup.setOnClickListener(v -> addItem("Plain Sweet Corn Soup", 110, R.drawable.plain_sweet_corn_soup));
        addVegManchawSoup.setOnClickListener(v     -> addItem("Veg Manchaw Soup", 130, R.drawable.veg_manchaw_soup));
        addNoodlesSoup.setOnClickListener(v        -> addItem("Noodles Soup", 130, R.drawable.noodles_soup));
        addHotSourSoup.setOnClickListener(v        -> addItem("Hot and Sour Soup", 130, R.drawable.hot_and_sour_soup));
        addVegClearSoup.setOnClickListener(v       -> addItem("Veg Clear Soup", 90, R.drawable.veg_clear_soup));
        addPalakSoup.setOnClickListener(v          -> addItem("Palak Soup", 130, R.drawable.palak_soup));
        addMashroomSoup.setOnClickListener(v       -> addItem("Mashroom Soup", 130, R.drawable.mashroom_soup));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(soup.this, CartActivity.class)));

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
