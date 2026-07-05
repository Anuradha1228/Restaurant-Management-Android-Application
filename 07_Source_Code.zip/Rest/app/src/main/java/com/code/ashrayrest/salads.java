package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class salads extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addGreenSalad, addKakadiSalad, addTomatoSalad,
            addTandooriSalad, addRussianSalad, addFruitSalad,
            addSproutsSalad, addCabbageSalad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_salads);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount    = findViewById(R.id.itemsCount);
        totalAmount   = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addGreenSalad    = findViewById(R.id.addGreenSalad);
        addKakadiSalad   = findViewById(R.id.addKakadiSalad);
        addTomatoSalad   = findViewById(R.id.addTomatoSalad);
        addTandooriSalad = findViewById(R.id.addTandooriSalad);
        addRussianSalad  = findViewById(R.id.addRussianSalad);
        addFruitSalad    = findViewById(R.id.addFruitSalad);
        addSproutsSalad  = findViewById(R.id.addSproutsSalad);
        addCabbageSalad  = findViewById(R.id.addCabbageSalad);

        addGreenSalad.setOnClickListener(v    -> addItem("Green Salad", 100, R.drawable.green_salad));
        addKakadiSalad.setOnClickListener(v   -> addItem("Kakadi Salad", 70, R.drawable.kakadi_salad));
        addTomatoSalad.setOnClickListener(v   -> addItem("Tomato Salad", 120, R.drawable.tomato_salad));
        addTandooriSalad.setOnClickListener(v -> addItem("Tandoori Salad", 100, R.drawable.tandoori_salad));
        addRussianSalad.setOnClickListener(v  -> addItem("Russian Salad", 150, R.drawable.img_30));
        addFruitSalad.setOnClickListener(v    -> addItem("Fruit Salad", 130, R.drawable.img_31));
        addSproutsSalad.setOnClickListener(v  -> addItem("Sprouts Salad", 110, R.drawable.img_32));
        addCabbageSalad.setOnClickListener(v  -> addItem("Cabbage Salad", 80, R.drawable.img_33));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(salads.this, CartActivity.class)));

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
