package com.ashray.restaurant.ui.customer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.Order;
import com.ashray.restaurant.utils.CartManager;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

/**
 * Payment screen with Cash on Delivery and Online payment options.
 * Online payment uses Razorpay integration (test mode).
 */
public class PaymentActivity extends AppCompatActivity {

    private RadioButton rbCOD, rbOnline;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        TextView tvOrderTotal = findViewById(R.id.tvOrderTotal);
        tvOrderTotal.setText(String.format("₹%.2f", CartManager.getInstance().getTotal()));

        rbCOD = findViewById(R.id.rbCOD);
        rbOnline = findViewById(R.id.rbOnline);

        // Mutual exclusivity for radio buttons
        rbCOD.setOnClickListener(v -> rbOnline.setChecked(false));
        rbOnline.setOnClickListener(v -> rbCOD.setChecked(false));
        rbCOD.setChecked(true);

        findViewById(R.id.btnConfirmPayment).setOnClickListener(v -> processPayment());
    }

    private void processPayment() {
        String paymentMethod = rbCOD.isChecked() ? "Cash on Delivery" : "Online (UPI/Razorpay)";

        if (rbOnline.isChecked()) {
            // Razorpay integration would go here in production
            // For now, simulate successful payment
            Toast.makeText(this, "Online payment simulated (test mode)", Toast.LENGTH_SHORT).show();
        }

        placeOrder(paymentMethod);
    }

    private void placeOrder(String paymentMethod) {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        CartManager cart = CartManager.getInstance();

        Order order = new Order();
        order.setCustomerId(uid);
        order.setItems(cart.getCartItems());
        order.setTableNumber(cart.getSelectedTable());
        order.setTotalAmount(cart.getTotal());
        order.setStatus("pending");
        order.setPaymentMethod(paymentMethod);
        order.setTimestamp(System.currentTimeMillis());

        // Get customer name
        db.collection("users").document(uid).get().addOnSuccessListener(doc -> {
            if (doc.exists()) {
                order.setCustomerName(doc.getString("name"));
            }

            // Save order to Firestore
            db.collection("orders").add(order)
                .addOnSuccessListener(docRef -> {
                    order.setId(docRef.getId());
                    docRef.update("id", docRef.getId());

                    // Navigate to bill
                    Intent intent = new Intent(this, BillActivity.class);
                    intent.putExtra("orderId", docRef.getId());
                    intent.putExtra("paymentMethod", paymentMethod);
                    startActivity(intent);

                    cart.clearCart();
                    finish();
                })
                .addOnFailureListener(e ->
                    Toast.makeText(this, "Order failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }
}
