package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class rice extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addPlainRice, addMasalaRice, addVegPulao, addVegShahiPulao,
            addGreenPeasPulao, addCurdRice, addNavratnaPulao, addPaneerPulao,
            addAashryaVegBiryani, addVegHydrabadiBiryani, addKajuMutterPulao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rice);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount    = findViewById(R.id.itemsCount);
        totalAmount   = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addPlainRice           = findViewById(R.id.addPlainRice);
        addMasalaRice          = findViewById(R.id.addMasalaRice);
        addVegPulao            = findViewById(R.id.addVegPulao);
        addVegShahiPulao       = findViewById(R.id.addVegShahiPulao);
        addGreenPeasPulao      = findViewById(R.id.addGreenPeasPulao);
        addCurdRice            = findViewById(R.id.addCurdRice);
        addNavratnaPulao       = findViewById(R.id.addNavratnaPulao);
        addPaneerPulao         = findViewById(R.id.addPaneerPulao);
        addAashryaVegBiryani   = findViewById(R.id.addAashryaVegBiryani);
        addVegHydrabadiBiryani = findViewById(R.id.addVegHydrabadiBiryani);
        addKajuMutterPulao     = findViewById(R.id.addKajuMutterPulao);

        addPlainRice.setOnClickListener(v           -> addItem("Plain Rice", 120, R.drawable.rice));
        addMasalaRice.setOnClickListener(v          -> addItem("Masala Rice", 150, R.drawable.masala_rice));
        addVegPulao.setOnClickListener(v            -> addItem("Veg Pulao", 170, R.drawable.veg_pulao));
        addVegShahiPulao.setOnClickListener(v       -> addItem("Veg Shahi Pulao", 180, R.drawable.veg_shahi_pulao));
        addGreenPeasPulao.setOnClickListener(v      -> addItem("Green Peas Pulao", 170, R.drawable.rice));
        addCurdRice.setOnClickListener(v            -> addItem("Curd Rice", 180, R.drawable.curd_rice));
        addNavratnaPulao.setOnClickListener(v       -> addItem("Navratna Pulao", 200, R.drawable.navratna_pulao));
        addPaneerPulao.setOnClickListener(v         -> addItem("Paneer Pulao", 200, R.drawable.paneer_pulao));
        addAashryaVegBiryani.setOnClickListener(v   -> addItem("Aashrya Veg Biryani", 220, R.drawable.veg_biryani));
        addVegHydrabadiBiryani.setOnClickListener(v -> addItem("Veg Hydrabadi Biryani", 220, R.drawable.veg_biryani));
        addKajuMutterPulao.setOnClickListener(v     -> addItem("Kaju Mutter Pulao", 190, R.drawable.paneer_pulao));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(rice.this, CartActivity.class)));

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
