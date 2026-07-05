package com.ashray.restaurant.ui.admin;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.MenuItem;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;

/**
 * Add or edit a menu item.
 */
public class AddEditMenuItemActivity extends AppCompatActivity {

    private TextInputEditText etName, etDescription, etPrice, etImage, etCategory;
    private SwitchMaterial switchPopular;
    private FirebaseFirestore db;
    private String itemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_menu_item);

        db = FirebaseFirestore.getInstance();

        etName = findViewById(R.id.etItemName);
        etDescription = findViewById(R.id.etItemDescription);
        etPrice = findViewById(R.id.etItemPrice);
        etImage = findViewById(R.id.etItemImage);
        etCategory = findViewById(R.id.etItemCategory);
        switchPopular = findViewById(R.id.switchPopular);

        itemId = getIntent().getStringExtra("itemId");

        // If editing, load existing data
        if (itemId != null) {
            db.collection("menu").document(itemId).get().addOnSuccessListener(doc -> {
                MenuItem item = doc.toObject(MenuItem.class);
                if (item != null) {
                    etName.setText(item.getName());
                    etDescription.setText(item.getDescription());
                    etPrice.setText(String.valueOf(item.getPrice()));
                    etImage.setText(item.getImageUrl());
                    etCategory.setText(item.getCategory());
                    switchPopular.setChecked(item.isPopular());
                }
            });
        }

        findViewById(R.id.btnSave).setOnClickListener(v -> saveItem());
    }

    private void saveItem() {
        String name = etName.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String image = etImage.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        boolean popular = switchPopular.isChecked();

        if (name.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Name and price are required", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceStr);
        MenuItem item = new MenuItem(name, desc, price, image, category, popular);

        if (itemId != null) {
            // Update existing
            db.collection("menu").document(itemId).set(item)
                .addOnSuccessListener(v -> {
                    Toast.makeText(this, "Item updated", Toast.LENGTH_SHORT).show();
                    finish();
                });
        } else {
            // Add new
            db.collection("menu").add(item)
                .addOnSuccessListener(ref -> {
                    Toast.makeText(this, "Item added", Toast.LENGTH_SHORT).show();
                    finish();
                });
        }
    }
}
