package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class customer_login extends AppCompatActivity {

    Button btnLogin, btnCreateAccount, btnManager, btnChef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_login);
        WinInsets.apply(this);

        // Initialize buttons
        btnLogin = findViewById(R.id.btnLogin);
        btnManager = findViewById(R.id.btnManager);

        // 👉 CUSTOMER LOGIN PAGE
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(customer_login.this, login.class);
            startActivity(intent);
        });
        btnManager.setOnClickListener(v -> {
            Intent intent = new Intent(customer_login.this, Manager.class);
            startActivity(intent);
        });

    }
}
