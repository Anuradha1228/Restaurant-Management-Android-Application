package com.code.ashrayrest;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class login extends AppCompatActivity {

    EditText etPhone, etPassword;
    Button btnLogin;
    TextView tvCreateAccount;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        WinInsets.apply(this);

        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLoginSubmit);
        tvCreateAccount = findViewById(R.id.tvRegister);
        dbHelper = new DatabaseHelper(this);

        btnLogin.setOnClickListener(v -> {

            String phone = etPhone.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            // Validate empty fields
            if (phone.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter phone and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validate phone (10 digits)
            if (!phone.matches("\\d{10}")) {
                Toast.makeText(this, "Enter a valid 10-digit phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validate password (min 6 characters)
            if (pass.length() < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check login
            boolean result = dbHelper.loginUser(phone, pass);

            if (result) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                // Save session so other screens (e.g. FeedbackActivity) can read the username
                getSharedPreferences("user_session", MODE_PRIVATE)
                        .edit()
                        .putString("username", phone)
                        .putString("role", "customer")
                        .apply();

                Intent intent = new Intent(login.this, User.class);
                intent.putExtra("phone", phone);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this, "Invalid phone or password", Toast.LENGTH_SHORT).show();
            }
        });

        tvCreateAccount.setOnClickListener(v -> {
            startActivity(new Intent(login.this, createaccount.class));
        });
    }
}