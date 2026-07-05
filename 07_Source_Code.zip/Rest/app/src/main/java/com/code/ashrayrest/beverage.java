package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class beverage extends AppCompatActivity {

    private TextView cartCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addTea, addCoffee, addJuice, addSoda, addMilkshake,
            addChocolate, addSandwich, addCookies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_beverage);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        cartCount      = findViewById(R.id.cartCount);
        totalAmount    = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addTea       = findViewById(R.id.addTea);
        addCoffee    = findViewById(R.id.addCoffee);
        addJuice     = findViewById(R.id.addJuice);
        addSoda      = findViewById(R.id.addSoda);
        addMilkshake = findViewById(R.id.addMilkshake);
        addChocolate = findViewById(R.id.addChocolate);
        addSandwich  = findViewById(R.id.addSandwich);
        addCookies   = findViewById(R.id.addCookies);

        addTea.setOnClickListener(v       -> addItem("Tea", 20, R.drawable.img_3));
        addCoffee.setOnClickListener(v    -> addItem("Coffee", 40, R.drawable.img_4));
        addJuice.setOnClickListener(v     -> addItem("Fresh Juice", 60, R.drawable.img_5));
        addSoda.setOnClickListener(v      -> addItem("Soda", 30, R.drawable.img_6));
        addMilkshake.setOnClickListener(v -> addItem("Milkshake", 80, R.drawable.img_7));
        addChocolate.setOnClickListener(v -> addItem("Chocolate", 50, R.drawable.img_15));
        addSandwich.setOnClickListener(v  -> addItem("Sandwich", 70, R.drawable.img_16));
        addCookies.setOnClickListener(v   -> addItem("Cookies", 30, R.drawable.img_18));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(beverage.this, CartActivity.class)));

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
        cartCount.setText("Items: " + CartData.cartList.size());
        totalAmount.setText("Total: ₹" + CartData.getTotalAmount());
    }
}
