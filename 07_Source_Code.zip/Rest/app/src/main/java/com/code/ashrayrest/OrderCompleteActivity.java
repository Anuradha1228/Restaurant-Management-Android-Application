package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class OrderCompleteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_complete);
        WinInsets.apply(this);

        findViewById(R.id.btnLeaveFeedback).setOnClickListener(v -> {
            startActivity(new Intent(this, FeedbackActivity.class));
            finish();
        });

        findViewById(R.id.btnViewBill).setOnClickListener(v -> {
            Order last = OrderData.getLastOrder();
            Intent intent = new Intent(this, BillActivity.class);
            if (last != null) {
                StringBuilder sb = new StringBuilder();
                for (MenuItem item : last.getItems()) {
                    sb.append(item.getName())
                      .append(" x").append(item.getQuantity())
                      .append(" = ₹").append(item.getPrice() * item.getQuantity())
                      .append("\n");
                }
                intent.putExtra("customer",   last.getCustomerName());
                intent.putExtra("payment",    last.getPaymentMethod());
                intent.putExtra("items",      sb.toString().trim());
                intent.putExtra("itemsPrice", last.getTotalAmount());
                intent.putExtra("tablePrice", last.getTablePrice());
            }
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btnBackHome).setOnClickListener(v -> {
            Intent intent = new Intent(this, User.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
