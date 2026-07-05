package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class main_course extends AppCompatActivity {

    private TextView cartCount, totalAmount;
    private MaterialButton viewCartButton;
    private MaterialButton addPaneerTikkaMasala, addPaneerMasala, addPaneerBurji, addPaneerMutter,
            addPaneerHandi, addPaneerKadai, addPaneerPalak, addPaneerKajuMutter,
            addPaneerKajuMasala, addPaneerKheemaMasala, addPaneerTufani, addVegKofta,
            addNargisKofta, addPaneerKofta, addAshraySpecial, addPaneerChingari,
            addKajuMasala, addVegChilimily, addVegPatiyala, addVegTufani, addPaneerTawa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_course);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        cartCount  = findViewById(R.id.cartCount);
        totalAmount = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addPaneerTikkaMasala  = findViewById(R.id.addPannerTikkaMasala);
        addPaneerMasala       = findViewById(R.id.addPaneerMasala);
        addPaneerBurji        = findViewById(R.id.addPaneerBurji);
        addPaneerMutter       = findViewById(R.id.addPaneerMutter);
        addPaneerHandi        = findViewById(R.id.addPaneerHandi);
        addPaneerKadai        = findViewById(R.id.addPaneerKadai);
        addPaneerPalak        = findViewById(R.id.addPaneerPalak);
        addPaneerKajuMutter   = findViewById(R.id.addPaneerKajuMutter);
        addPaneerKajuMasala   = findViewById(R.id.addPaneerKajuMasala);
        addPaneerKheemaMasala = findViewById(R.id.addPaneerKheemaMasala);
        addPaneerTufani       = findViewById(R.id.addPaneerTufani);
        addVegKofta           = findViewById(R.id.addVegKofta);
        addNargisKofta        = findViewById(R.id.addNargisKofta);
        addPaneerKofta        = findViewById(R.id.addPaneerKofta);
        addAshraySpecial      = findViewById(R.id.addAshraySpecial);
        addPaneerChingari     = findViewById(R.id.addPaneerChingari);
        addKajuMasala         = findViewById(R.id.addKajuMasala);
        addVegChilimily       = findViewById(R.id.addVegChilimily);
        addVegPatiyala        = findViewById(R.id.addVegPatiyala);
        addVegTufani          = findViewById(R.id.addVegTufani);
        addPaneerTawa         = findViewById(R.id.addPaneerTawa);

        addPaneerTikkaMasala.setOnClickListener(v  -> addItem("Paneer Tikka Masala", 240, R.drawable.paneer_tikka_masala));
        addPaneerMasala.setOnClickListener(v       -> addItem("Paneer Masala", 230, R.drawable.maincourse));
        addPaneerBurji.setOnClickListener(v        -> addItem("Paneer Burji", 250, R.drawable.paneer_burji));
        addPaneerMutter.setOnClickListener(v       -> addItem("Paneer Mutter", 230, R.drawable.paneer_mutter));
        addPaneerHandi.setOnClickListener(v        -> addItem("Paneer Handi", 250, R.drawable.paneer_handi));
        addPaneerKadai.setOnClickListener(v        -> addItem("Paneer Kadai", 250, R.drawable.maincourse));
        addPaneerPalak.setOnClickListener(v        -> addItem("Paneer Palak", 230, R.drawable.paneer_palak));
        addPaneerKajuMutter.setOnClickListener(v   -> addItem("Paneer Kaju Mutter", 240, R.drawable.maincourse));
        addPaneerKajuMasala.setOnClickListener(v   -> addItem("Paneer Kaju Masala", 240, R.drawable.paneer_kaju_masala));
        addPaneerKheemaMasala.setOnClickListener(v -> addItem("Paneer Kheema Masala", 250, R.drawable.paneer_kheema_masala));
        addPaneerTufani.setOnClickListener(v       -> addItem("Paneer Tufani", 240, R.drawable.maincourse));
        addVegKofta.setOnClickListener(v           -> addItem("Veg Kofta", 230, R.drawable.veg_kofta));
        addNargisKofta.setOnClickListener(v        -> addItem("Nargis Kofta", 230, R.drawable.veg_kofta));
        addPaneerKofta.setOnClickListener(v        -> addItem("Paneer Kofta", 240, R.drawable.veg_kofta));
        addAshraySpecial.setOnClickListener(v      -> addItem("Ashray Special", 300, R.drawable.maincourse));
        addPaneerChingari.setOnClickListener(v     -> addItem("Paneer Chingari", 250, R.drawable.paneer_chingari));
        addKajuMasala.setOnClickListener(v         -> addItem("Kaju Masala", 240, R.drawable.paneer_kaju_masala));
        addVegChilimily.setOnClickListener(v       -> addItem("Veg Chilimily", 240, R.drawable.paneer_chingari));
        addVegPatiyala.setOnClickListener(v        -> addItem("Veg Patiyala", 300, R.drawable.veg_patiyala));
        addVegTufani.setOnClickListener(v          -> addItem("Veg Tufani", 300, R.drawable.paneer_chingari));
        addPaneerTawa.setOnClickListener(v         -> addItem("Paneer Tawa", 300, R.drawable.paneer_kheema_masala));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(main_course.this, CartActivity.class)));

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
