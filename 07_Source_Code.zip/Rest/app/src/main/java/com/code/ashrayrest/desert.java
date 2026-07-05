package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class desert extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addChocolateBrownie, addVanillaIceCream, addGulabJamun,
            addStrawberryShortcake, addRasgulla, addChocolateMousse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_desert);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount     = findViewById(R.id.itemsCount);
        totalAmount    = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addChocolateBrownie    = findViewById(R.id.addChocolateBrownie);
        addVanillaIceCream     = findViewById(R.id.addVanillaIceCream);
        addGulabJamun          = findViewById(R.id.addGulabJamun);
        addStrawberryShortcake = findViewById(R.id.addStrawberryShortcake);
        addRasgulla            = findViewById(R.id.addRasgulla);
        addChocolateMousse     = findViewById(R.id.addChocolateMousse);

        addChocolateBrownie.setOnClickListener(v    -> addItem("Chocolate Brownie", 150, R.drawable.brownie));
        addVanillaIceCream.setOnClickListener(v     -> addItem("Vanilla Ice Cream", 120, R.drawable.img_14));
        addGulabJamun.setOnClickListener(v          -> addItem("Gulab Jamun", 100, R.drawable.gulab_jamun));
        addStrawberryShortcake.setOnClickListener(v -> addItem("Strawberry Shortcake", 180, R.drawable.img_18));
        addRasgulla.setOnClickListener(v            -> addItem("Rasgulla", 90, R.drawable.rasgulla));
        addChocolateMousse.setOnClickListener(v     -> addItem("Chocolate Mousse", 160, R.drawable.img_19));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(desert.this, CartActivity.class)));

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
