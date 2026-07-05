package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BillActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill);
        WinInsets.apply(this);

        String customer    = getIntent().getStringExtra("customer");
        String payment     = getIntent().getStringExtra("payment");
        String items       = getIntent().getStringExtra("items");
        int itemsPrice     = getIntent().getIntExtra("itemsPrice", 0);
        int tablePrice     = getIntent().getIntExtra("tablePrice", 0);

        TextView tvCustomer   = findViewById(R.id.tvBillCustomer);
        TextView tvPayment    = findViewById(R.id.tvBillPayment);
        TextView tvItems      = findViewById(R.id.tvBillItems);
        TextView tvItemsPrice = findViewById(R.id.tvBillItemsPrice);
        TextView tvTablePrice = findViewById(R.id.tvBillTablePrice);
        TextView tvTotal      = findViewById(R.id.tvBillTotal);

        tvCustomer.setText("Customer: " + (customer != null ? customer : "—"));
        tvPayment.setText("Payment: " + (payment != null ? payment : "—"));
        tvItems.setText(items != null ? items : "—");
        tvItemsPrice.setText("₹" + itemsPrice);
        tvTablePrice.setText("₹" + tablePrice);
        tvTotal.setText("₹" + (itemsPrice + tablePrice));

        findViewById(R.id.btnBillHome).setOnClickListener(v -> {
            Intent intent = new Intent(this, User.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
