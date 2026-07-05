package com.code.ashrayrest;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SalesDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sales_dashboard);
        WinInsets.apply(this);
        loadStats();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStats();
    }

    private void loadStats() {
        ArrayList<Order> orders = OrderData.getAllOrders();

        int total    = orders.size();
        int pending  = 0, started = 0, done = 0;
        int cash = 0, upi = 0, card = 0;
        int revenue  = 0;

        for (Order o : orders) {
            revenue += o.getFinalAmount();
            switch (o.getStatus()) {
                case "Started": started++; break;
                case "Done":    done++;    break;
                default:        pending++; break;
            }
            String pm = o.getPaymentMethod();
            if ("UPI".equals(pm))                    upi++;
            else if ("Card".equals(pm))              card++;
            else                                     cash++;
        }

        int avg = total > 0 ? revenue / total : 0;

        TextView tvRevenue = findViewById(R.id.tvTotalRevenue);
        TextView tvOrders  = findViewById(R.id.tvTotalOrders);
        TextView tvPending = findViewById(R.id.tvPendingOrders);
        TextView tvStarted = findViewById(R.id.tvStartedOrders);
        TextView tvDone    = findViewById(R.id.tvDoneOrders);
        TextView tvCash    = findViewById(R.id.tvCashCount);
        TextView tvUpi     = findViewById(R.id.tvUpiCount);
        TextView tvCard    = findViewById(R.id.tvCardCount);
        TextView tvAvg     = findViewById(R.id.tvAvgOrder);

        tvRevenue.setText("₹" + revenue);
        tvOrders.setText(String.valueOf(total));
        tvPending.setText(String.valueOf(pending));
        tvStarted.setText(String.valueOf(started));
        tvDone.setText(String.valueOf(done));
        tvCash.setText(cash + " orders");
        tvUpi.setText(upi + " orders");
        tvCard.setText(card + " orders");
        tvAvg.setText("₹" + avg);
    }
}
