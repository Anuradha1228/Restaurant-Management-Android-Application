package com.ashray.restaurant.ui.customer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.BillAdapter;
import com.ashray.restaurant.models.CartItem;
import com.ashray.restaurant.models.Order;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Displays detailed bill after order placement.
 */
public class BillActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill);

        String orderId = getIntent().getStringExtra("orderId");
        String paymentMethod = getIntent().getStringExtra("paymentMethod");

        TextView tvBillDate = findViewById(R.id.tvBillDate);
        TextView tvGrandTotal = findViewById(R.id.tvGrandTotal);
        TextView tvPaymentMethod = findViewById(R.id.tvPaymentMethod);
        TextView tvTableInfo = findViewById(R.id.tvTableInfo);
        RecyclerView rvBillItems = findViewById(R.id.rvBillItems);
        rvBillItems.setLayoutManager(new LinearLayoutManager(this));

        tvBillDate.setText(new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date()));
        tvPaymentMethod.setText("Payment: " + paymentMethod);

        // Load order details
        FirebaseFirestore.getInstance().collection("orders").document(orderId).get()
            .addOnSuccessListener(doc -> {
                Order order = doc.toObject(Order.class);
                if (order != null) {
                    tvGrandTotal.setText(String.format("₹%.2f", order.getTotalAmount()));
                    tvTableInfo.setText(order.getTableNumber() > 0 ?
                        "Table: " + order.getTableNumber() : "No table booked");
                    rvBillItems.setAdapter(new BillAdapter(order.getItems()));
                }
            });

        findViewById(R.id.btnGiveFeedback).setOnClickListener(v -> {
            Intent intent = new Intent(this, FeedbackActivity.class);
            intent.putExtra("orderId", orderId);
            startActivity(intent);
            finish();
        });
    }
}
