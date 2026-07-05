package com.code.ashrayrest;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FeedbackActivity extends AppCompatActivity {

    private EditText etComment;
    private RatingBar ratingBar;
    private Button btnSubmit;

    private String tableId; // ✅ store table id

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);
        WinInsets.apply(this);

        etComment = findViewById(R.id.etFeedback);
        ratingBar = findViewById(R.id.ratingBar);
        btnSubmit = findViewById(R.id.btnSubmitFeedback);

        // ✅ Get tableId from intent
        tableId = getIntent().getStringExtra("tableId");

        btnSubmit.setOnClickListener(v -> {

            String comment = etComment.getText().toString().trim();
            int rating = (int) ratingBar.getRating();

            if (rating == 0) {
                Toast.makeText(this, "Please give rating", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Get username
            SharedPreferences prefs = getSharedPreferences("user_session", MODE_PRIVATE);
            String userName = prefs.getString("username", "Unknown");

            // ✅ Save feedback
            Feedback feedback = new Feedback(userName, rating, comment);
            FeedbackData.addFeedback(this, feedback);

            // ✅ UNBOOK TABLE AFTER FEEDBACK
            if (tableId != null) {
                TableData.unbookTable(this, tableId);
            }

            Toast.makeText(this, "Feedback Submitted & Table Released!", Toast.LENGTH_LONG).show();

            // ✅ Go back to Table screen
            Intent intent = new Intent(this, TableActivity.class);
            startActivity(intent);
            finish();
        });
    }
}