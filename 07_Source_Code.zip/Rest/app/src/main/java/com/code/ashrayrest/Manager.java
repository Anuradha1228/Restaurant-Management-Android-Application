package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Manager extends AppCompatActivity {
    Button btnAdmin, btnChef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager);
        WinInsets.apply(this);
        btnAdmin = findViewById(R.id.btnAdmin);
        btnChef = findViewById(R.id.btnChef);

        btnChef.setOnClickListener(v -> {
            Intent intent = new Intent(Manager.this, Chef.class);
            startActivity(intent);
        });
        btnAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(Manager.this, admin.class);
            startActivity(intent);
        });
    }
}