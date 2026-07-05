package com.code.ashrayrest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RemoveChefActivity extends AppCompatActivity {

    EditText etUsername;
    Button btnRemove;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remove_chef);
        WinInsets.apply(this);

        etUsername = findViewById(R.id.etChefUsername);
        btnRemove  = findViewById(R.id.btnRemoveChef);

        btnRemove.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            if (user.isEmpty()) {
                etUsername.setError("Enter username");
                return;
            }
            if (!ChefData.usernameExists(this, user)) {
                Toast.makeText(this, "No chef found with that username", Toast.LENGTH_SHORT).show();
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Remove Chef")
                    .setMessage("Remove chef \"" + user + "\" from the system?")
                    .setPositiveButton("Remove", (d, w) -> {
                        ChefData.removeChef(this, user);
                        Toast.makeText(this, "Chef removed successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}
