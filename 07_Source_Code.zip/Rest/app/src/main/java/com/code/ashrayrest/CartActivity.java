package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

public class CartActivity extends AppCompatActivity {

    private TextView itemsCount, totalAmount;
    private RecyclerView cartRecyclerView;
    private CartAdapter adapter;
    private TextInputEditText etSpecialInstructions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        WinInsets.apply(this);

        cartRecyclerView       = findViewById(R.id.cartRecyclerView);
        itemsCount             = findViewById(R.id.itemsCount);
        totalAmount            = findViewById(R.id.totalAmount);
        etSpecialInstructions  = findViewById(R.id.etSpecialInstructions);
        Button proceedButton   = findViewById(R.id.proceedButton);

        // Setup RecyclerView
        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(CartData.cartList, this::updateCartSummary);
        cartRecyclerView.setAdapter(adapter);

        // Initial summary
        updateCartSummary();

        // Proceed button → pass cart data to payment activity
        proceedButton.setOnClickListener(v -> {
            String instructions = etSpecialInstructions.getText().toString().trim();
            Intent intent = new Intent(CartActivity.this, payment.class);
            intent.putExtra("specialInstructions", instructions);
            startActivity(intent);
        });
    }

    // Update item count and total amount dynamically
    private void updateCartSummary() {
        int items = CartData.cartList.size();
        itemsCount.setText("Items: " + items);

        int itemTotal = adapter.getAdapterTotal();
        totalAmount.setText("Total: ₹" + itemTotal);
    }
}
