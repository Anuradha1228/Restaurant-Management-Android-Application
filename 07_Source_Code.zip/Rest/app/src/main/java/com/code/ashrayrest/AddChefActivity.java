package com.code.ashrayrest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddChefActivity extends AppCompatActivity {

    EditText etName, etPhone, etAadhar, etUsername, etPassword;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_chef);
        WinInsets.apply(this);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAadhar = findViewById(R.id.etAadhar);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnAdd = findViewById(R.id.btnAddChef);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String aadhar = etAadhar.getText().toString().trim();
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            // VALIDATION
            if (name.isEmpty() || phone.isEmpty() || aadhar.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.length() != 10) {
                Toast.makeText(this, "Enter valid 10-digit phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            if (aadhar.length() != 12) {
                Toast.makeText(this, "Enter valid 12-digit Aadhaar number", Toast.LENGTH_SHORT).show();
                return;
            }

            if (ChefData.usernameExists(this, user)) {
                etUsername.setError("Username already taken");
                return;
            }

            ChefData.addChef(this, name, phone, aadhar, user, pass);

            Toast.makeText(this, "Chef added successfully", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
