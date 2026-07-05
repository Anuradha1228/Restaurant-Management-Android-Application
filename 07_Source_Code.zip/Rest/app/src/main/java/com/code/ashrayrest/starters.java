package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class starters extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private MaterialButton viewCartButton;

    private MaterialButton addGobiManchurian, addVegManchurian, addPaneerChilly, addPaneerManchurian,
            addMashroomManchurian, addVeg65, addFingerChips, addRostedPapad,
            addFryPapad, addMasalaPapad, addPaneerLollypop, addVegCrispy,
            addVegChilly, addPaneerMashroomChilly, addBabyCornMashroomChilly,
            addRostedMasalaPapad, addOnionPakoda, addMashroomChilly, addVegHarabaraKabab,
            addVegSheekKabab, addPaneerTikka;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_starters);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        itemsCount    = findViewById(R.id.itemsCount);
        totalAmount   = findViewById(R.id.totalAmount);
        viewCartButton = findViewById(R.id.viewCartButton);

        addGobiManchurian         = findViewById(R.id.addGobiManchurian);
        addVegManchurian          = findViewById(R.id.addVegManchurian);
        addPaneerChilly           = findViewById(R.id.addPaneerChilly);
        addPaneerManchurian       = findViewById(R.id.addPaneerManchurian);
        addMashroomManchurian     = findViewById(R.id.addMashroomManchurian);
        addVeg65                  = findViewById(R.id.addVeg65);
        addFingerChips            = findViewById(R.id.addFingerChips);
        addRostedPapad            = findViewById(R.id.addRostedPapad);
        addFryPapad               = findViewById(R.id.addFryPapad);
        addMasalaPapad            = findViewById(R.id.addMasalaPapad);
        addPaneerLollypop         = findViewById(R.id.addPaneerLollypop);
        addVegCrispy              = findViewById(R.id.addVegCrispy);
        addVegChilly              = findViewById(R.id.addVegChilly);
        addPaneerMashroomChilly   = findViewById(R.id.addPaneerMashroomChilly);
        addBabyCornMashroomChilly = findViewById(R.id.addBabyCornMashroomChilly);
        addRostedMasalaPapad      = findViewById(R.id.addRostedMasalaPapad);
        addOnionPakoda            = findViewById(R.id.addOnionPakoda);
        addMashroomChilly         = findViewById(R.id.addMashroomChilly);
        addVegHarabaraKabab       = findViewById(R.id.addVegHarabaraKabab);
        addVegSheekKabab          = findViewById(R.id.addVegSheekKabab);
        addPaneerTikka            = findViewById(R.id.addPaneerTikka);

        addGobiManchurian.setOnClickListener(v         -> addItem("Gobi Manchurian", 160, R.drawable.gobi_manchurian));
        addVegManchurian.setOnClickListener(v          -> addItem("Veg Manchurian", 160, R.drawable.gobi_manchurian));
        addPaneerChilly.setOnClickListener(v           -> addItem("Paneer Chilly", 240, R.drawable.paneer_chili));
        addPaneerManchurian.setOnClickListener(v       -> addItem("Paneer Manchurian", 240, R.drawable.paneer_manchurian));
        addMashroomManchurian.setOnClickListener(v     -> addItem("Mashroom Manchurian", 220, R.drawable.mashroom_manchurian));
        addVeg65.setOnClickListener(v                  -> addItem("Veg 65", 170, R.drawable.veg_sixtyfive));
        addFingerChips.setOnClickListener(v            -> addItem("Finger Chips", 100, R.drawable.finger_chips));
        addRostedPapad.setOnClickListener(v            -> addItem("Rosted Papad", 25, R.drawable.rosted_papad));
        addFryPapad.setOnClickListener(v               -> addItem("Fry Papad", 30, R.drawable.fry_papad));
        addMasalaPapad.setOnClickListener(v            -> addItem("Masala Papad", 50, R.drawable.masala_papad));
        addPaneerLollypop.setOnClickListener(v         -> addItem("Paneer Lollypop", 260, R.drawable.paneer_lollypop));
        addVegCrispy.setOnClickListener(v              -> addItem("Veg Crispy", 260, R.drawable.veg_crispy));
        addVegChilly.setOnClickListener(v              -> addItem("Veg Chilly", 240, R.drawable.veg_chilly));
        addPaneerMashroomChilly.setOnClickListener(v   -> addItem("Paneer Mashroom Chilly", 260, R.drawable.paneer_mashroom_chilly));
        addBabyCornMashroomChilly.setOnClickListener(v -> addItem("Baby Corn Mashroom Chilly", 240, R.drawable.baby_corn_mashroom_chilly));
        addRostedMasalaPapad.setOnClickListener(v      -> addItem("Rosted Masala Papad", 50, R.drawable.masala_papad));
        addOnionPakoda.setOnClickListener(v            -> addItem("Onion Pakoda", 100, R.drawable.onion_pakoda));
        addMashroomChilly.setOnClickListener(v         -> addItem("Mashroom Chilly", 230, R.drawable.mashroom_manchurian));
        addVegHarabaraKabab.setOnClickListener(v       -> addItem("Veg Harabara Kabab", 280, R.drawable.harabharakabba));
        addVegSheekKabab.setOnClickListener(v          -> addItem("Veg Sheek Kabab", 310, R.drawable.veg_sheek_kabab));
        addPaneerTikka.setOnClickListener(v            -> addItem("Paneer Tikka Dry", 310, R.drawable.paneertika));

        viewCartButton.setOnClickListener(v ->
                startActivity(new Intent(starters.this, CartActivity.class)));

        updateCartSummary();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartSummary();
    }

    private void addItem(String name, int price, int imageRes) {
        CartData.addItem(name, price, imageRes);
        Toast.makeText(this, name + " added to cart", Toast.LENGTH_SHORT).show();
        updateCartSummary();
    }

    private void updateCartSummary() {
        itemsCount.setText("Items: " + CartData.cartList.size());
        totalAmount.setText("Total: ₹" + CartData.getTotalAmount());
    }
}
