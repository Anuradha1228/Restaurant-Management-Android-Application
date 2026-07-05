package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class thali extends AppCompatActivity {

    private TextView cartCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addPunjabiThali, addAashryaSpecialThali, addSouthThali,
            addGujaratiThali, addRajasthaniThali, addMaharashtrianThali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thali);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        cartCount      = findViewById(R.id.itemsCount);
        totalAmount    = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addPunjabiThali        = findViewById(R.id.addPunjabiThali);
        addAashryaSpecialThali = findViewById(R.id.addAashryaSpecialThali);
        addSouthThali          = findViewById(R.id.addSouthThali);
        addGujaratiThali       = findViewById(R.id.addGujaratiThali);
        addRajasthaniThali     = findViewById(R.id.addRajasthaniThali);
        addMaharashtrianThali  = findViewById(R.id.addMaharashtrianThali);

        addPunjabiThali.setOnClickListener(v        -> addToCart("Punjabi Thali", 230, R.drawable.thali_2));
        addAashryaSpecialThali.setOnClickListener(v -> addToCart("Aashrya Special Thali", 280, R.drawable.thali));
        addSouthThali.setOnClickListener(v          -> addToCart("South Indian Thali", 200, R.drawable.img_28));
        addGujaratiThali.setOnClickListener(v       -> addToCart("Gujarati Thali", 220, R.drawable.img_27));
        addRajasthaniThali.setOnClickListener(v     -> addToCart("Rajasthani Thali", 250, R.drawable.img_26));
        addMaharashtrianThali.setOnClickListener(v  -> addToCart("Maharashtrian Thali", 210, R.drawable.img_29));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(thali.this, CartActivity.class)));

        updateCartSummary();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartSummary();
    }

    private void addToCart(String name, int price, int imageRes) {
        CartData.addItem(name, price, imageRes);
        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
        updateCartSummary();
    }

    private void updateCartSummary() {
        cartCount.setText("Items: " + CartData.cartList.size());
        totalAmount.setText("Total: ₹" + CartData.getTotalAmount());
    }
}
