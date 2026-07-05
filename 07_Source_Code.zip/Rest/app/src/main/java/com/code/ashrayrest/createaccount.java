package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class createaccount extends AppCompatActivity {

    EditText etFullName, etPhone, etEmail, etPassword, etConfirmPassword;
    Button btnRegister;
    TextView tvAlreadyAccount;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_createaccount);
        WinInsets.apply(this);

        dbHelper = new DatabaseHelper(this);

        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvAlreadyAccount = findViewById(R.id.tvAlreadyAccount);

        btnRegister.setOnClickListener(v -> registerUser());
        tvAlreadyAccount.setOnClickListener(v -> {
            startActivity(new Intent(createaccount.this, login.class));
            finish();
        });
    }

    private void registerUser() {

        String name = etFullName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();
        String confirmPass = etConfirmPassword.getText().toString().trim();

        // FIELD EMPTY CHECK
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty() ||
                pass.isEmpty() || confirmPass.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // PHONE VALIDATION (10 digits)
        if (phone.length() != 10 || !phone.matches("\\d{10}")) {
            Toast.makeText(this, "Enter valid 10-digit mobile number", Toast.LENGTH_SHORT).show();
            return;
        }

        // CHECK IF PHONE EXISTS
        if (dbHelper.phoneExists(phone)) {
            Toast.makeText(this, "Phone number already registered!", Toast.LENGTH_SHORT).show();
            return;
        }

// EMAIL VALIDATION
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || !email.contains("@")) {
            Toast.makeText(this, "Enter valid email address", Toast.LENGTH_SHORT).show();
            return;
        }

// CHECK IF EMAIL EXISTS
        if (dbHelper.emailExists(email)) {
            Toast.makeText(this, "Email already registered!", Toast.LENGTH_SHORT).show();
            return;
        }

        // PASSWORD LENGTH
        if (pass.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // PASSWORD MATCH
        if (!pass.equals(confirmPass)) {
            Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
            return;
        }

        // REGISTER USER
        boolean result = dbHelper.registerUser(name, phone, email, pass);

        if (result) {
            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(createaccount.this, login.class));
            finish();
        } else {
            Toast.makeText(this, "Failed! Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}