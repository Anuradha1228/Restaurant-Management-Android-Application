package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class admin extends AppCompatActivity {

    EditText editTextUsername, editTextPassword;
    Button buttonLogin;

    // Allowed admin usernames
    private final String[] ADMIN_USERNAMES = {"manager", "admin"};

    // Password for both admins
    private final String ADMIN_PASSWORD = "123456";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);
        WinInsets.apply(this);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);

        buttonLogin.setOnClickListener(v -> {
            String username = editTextUsername.getText().toString().trim();
            String password = editTextPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isAdmin(username) && password.equals(ADMIN_PASSWORD)) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                getSharedPreferences("user_session", MODE_PRIVATE)
                        .edit()
                        .putString("username", username)
                        .putString("role", "admin")
                        .apply();
                Intent intent = new Intent(admin.this, HomeActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Helper method to check if username is in list
    private boolean isAdmin(String username) {
        for (String admin : ADMIN_USERNAMES) {
            if (admin.equals(username)) return true;
        }
        return false;
    }
}