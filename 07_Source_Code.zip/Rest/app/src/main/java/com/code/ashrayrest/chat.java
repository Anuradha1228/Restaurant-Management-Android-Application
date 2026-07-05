package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class chat extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addPaniPuri, addSevPuri, addDahiPuri,
            addAlooTikki, addBhelPuri, addCornChaat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount     = findViewById(R.id.itemsCount);
        totalAmount    = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addPaniPuri  = findViewById(R.id.addPaniPuri);
        addSevPuri   = findViewById(R.id.addSevPuri);
        addDahiPuri  = findViewById(R.id.addDahiPuri);
        addAlooTikki = findViewById(R.id.addAlooTikki);
        addBhelPuri  = findViewById(R.id.addBhelPuri);
        addCornChaat = findViewById(R.id.addCornChaat);

        addPaniPuri.setOnClickListener(v  -> addItem("Pani Puri", 50, R.drawable.img_8));
        addSevPuri.setOnClickListener(v   -> addItem("Sev Puri", 60, R.drawable.img_9));
        addDahiPuri.setOnClickListener(v  -> addItem("Dahi Puri", 70, R.drawable.img_10));
        addAlooTikki.setOnClickListener(v -> addItem("Aloo Tikki", 60, R.drawable.img_20));
        addBhelPuri.setOnClickListener(v  -> addItem("Bhel Puri", 55, R.drawable.img_21));
        addCornChaat.setOnClickListener(v -> addItem("Corn Chaat", 70, R.drawable.img_22));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(chat.this, CartActivity.class)));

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
