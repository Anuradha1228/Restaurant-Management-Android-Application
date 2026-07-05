package com.code.ashrayrest;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class payment extends AppCompatActivity {

    private EditText etUserName;
    private CheckBox cbCashOnDelivery, cbUPI, cbCardPayment;
    private Button btnPlaceOrder;

    private TextView tvTablePrice, tvItemsPrice, tvFinalTotal;

    private int tablePrice = 0;
    private int itemsPrice = 0;

    private String bookedTableId;
    private String specialInstructions = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);
        WinInsets.apply(this);

        tablePrice           = getIntent().getIntExtra("tablePrice", 0);
        bookedTableId        = getIntent().getStringExtra("tableId");
        specialInstructions  = getIntent().getStringExtra("specialInstructions");
        if (specialInstructions == null) specialInstructions = "";

        etUserName = findViewById(R.id.etUserName);

        cbCashOnDelivery = findViewById(R.id.cbCashOnDelivery);
        cbUPI = findViewById(R.id.cbUPI);
        cbCardPayment = findViewById(R.id.cbCardPayment);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        tvTablePrice = findViewById(R.id.tvTablePrice);
        tvItemsPrice = findViewById(R.id.tvItemsPrice);
        tvFinalTotal = findViewById(R.id.tvFinalTotal);

        calculatePrices();
        setupPaymentSelection();

        btnPlaceOrder.setOnClickListener(v -> placeOrder());
    }

    private void setupPaymentSelection() {
        cbCashOnDelivery.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) { cbUPI.setChecked(false); cbCardPayment.setChecked(false); }
        });
        cbUPI.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) { cbCashOnDelivery.setChecked(false); cbCardPayment.setChecked(false); }
        });
        cbCardPayment.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) { cbCashOnDelivery.setChecked(false); cbUPI.setChecked(false); }
        });
    }

    private void calculatePrices() {
        itemsPrice = 0;
        for (MenuItem item : CartData.cartList) {
            itemsPrice += item.getPrice() * item.getQuantity();
        }

        tvTablePrice.setText("Table Price: ₹" + tablePrice);
        tvItemsPrice.setText("Items Price: ₹" + itemsPrice);

        int finalTotal = tablePrice + itemsPrice;
        tvFinalTotal.setText("Final Total: ₹" + finalTotal);
    }

    private void placeOrder() {
        String name = etUserName.getText().toString().trim();

        if (name.isEmpty()) {
            etUserName.setError("Enter your name");
            return;
        }

        if (!cbCashOnDelivery.isChecked() && !cbUPI.isChecked() && !cbCardPayment.isChecked()) {
            Toast.makeText(this, "Select a payment method", Toast.LENGTH_SHORT).show();
            return;
        }

        String paymentMethod = cbCashOnDelivery.isChecked() ? "Cash On Delivery" :
                cbUPI.isChecked() ? "UPI" : "Card";

        if (cbUPI.isChecked()) openUPIPayment();
        else if (cbCardPayment.isChecked()) openCardPayment();
        else finalizeOrder(name, paymentMethod);
    }

    private void finalizeOrder(String name, String paymentMethod) {
        // Save order
        saveOrder(name, paymentMethod);

        // Mark table as booked
        if (bookedTableId != null) {
            TableData.bookTable(this, bookedTableId);
        }

        // Go back to TableActivity
        startActivity(new Intent(this, LoadingActivity.class));
        finish();
    }

    private void saveOrder(String name, String paymentMethod) {
        ArrayList<MenuItem> orderItems = new ArrayList<>(CartData.cartList);
        int totalItemPrice = itemsPrice;

        Order order = new Order(name, paymentMethod, orderItems, totalItemPrice, tablePrice);
        order.setSpecialInstructions(specialInstructions);
        OrderData.addOrder(order);

        // Persist name so User.java can match chef notifications
        getSharedPreferences("user_session", MODE_PRIVATE)
                .edit().putString("name", name).apply();

        Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show();
        CartData.clearCart();
    }

    private void openUPIPayment() {
        String upiUri = "upi://pay?pa=7249430235@ybl&pn=Restaurant&tr=1234567890" +
                "&tn=Order+Payment&am=" + (itemsPrice + tablePrice) + "&cu=INR";

        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(upiUri));
        try {
            startActivity(Intent.createChooser(intent, "Pay with UPI"));
        } catch (Exception e) {
            Toast.makeText(this, "No UPI app found. Install Google Pay, PhonePe, or Paytm.", Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private void openCardPayment() {
        Toast.makeText(this, "Redirecting to Card Payment...", Toast.LENGTH_SHORT).show();
        finalizeOrder(etUserName.getText().toString().trim(), "Card");
    }
}
