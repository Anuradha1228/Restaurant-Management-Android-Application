package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class dal extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addDalFry, addTadkaDal, addDalMakhani,
            addChanaDal, addMoongDal, addMasoorDal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dal);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount     = findViewById(R.id.itemsCount);
        totalAmount    = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addDalFry    = findViewById(R.id.addDalFry);
        addTadkaDal  = findViewById(R.id.addTadkaDal);
        addDalMakhani = findViewById(R.id.addDalMakhani);
        addChanaDal  = findViewById(R.id.addChanaDal);
        addMoongDal  = findViewById(R.id.addMoongDal);
        addMasoorDal = findViewById(R.id.addMasoorDal);

        addDalFry.setOnClickListener(v     -> addItem("Dal Fry", 120, R.drawable.img_11));
        addTadkaDal.setOnClickListener(v   -> addItem("Tadka Dal", 130, R.drawable.img_12));
        addDalMakhani.setOnClickListener(v -> addItem("Dal Makhani", 150, R.drawable.img_13));
        addChanaDal.setOnClickListener(v   -> addItem("Chana Dal", 140, R.drawable.img_22));
        addMoongDal.setOnClickListener(v   -> addItem("Moong Dal", 130, R.drawable.img_23));
        addMasoorDal.setOnClickListener(v  -> addItem("Masoor Dal", 125, R.drawable.img_24));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(dal.this, CartActivity.class)));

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
