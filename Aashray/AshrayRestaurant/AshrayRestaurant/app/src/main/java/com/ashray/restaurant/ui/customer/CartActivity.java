package com.ashray.restaurant.ui.customer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.CartAdapter;
import com.ashray.restaurant.utils.CartManager;
import com.google.android.material.appbar.MaterialToolbar;

/**
 * Shows cart items and allows proceeding to payment.
 */
public class CartActivity extends AppCompatActivity {

    private CartAdapter adapter;
    private TextView tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rvCart = findViewById(R.id.rvCart);
        tvTotal = findViewById(R.id.tvTotal);

        rvCart.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(CartManager.getInstance().getCartItems(), position -> {
            CartManager.getInstance().removeItem(position);
            adapter.notifyDataSetChanged();
            updateTotal();
        });
        rvCart.setAdapter(adapter);
        updateTotal();

        findViewById(R.id.btnPlaceOrder).setOnClickListener(v -> {
            if (CartManager.getInstance().getCartItems().isEmpty()) {
                Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(this, PaymentActivity.class));
        });
    }

    private void updateTotal() {
        tvTotal.setText(String.format("₹%.2f", CartManager.getInstance().getTotal()));
    }
}
