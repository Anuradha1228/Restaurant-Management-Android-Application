package com.ashray.restaurant.ui.customer;

import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.Feedback;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

/**
 * Allows customers to rate and review their experience.
 */
public class FeedbackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RatingBar ratingBar = findViewById(R.id.ratingBar);
        TextInputEditText etComment = findViewById(R.id.etComment);
        String orderId = getIntent().getStringExtra("orderId");

        findViewById(R.id.btnSubmitFeedback).setOnClickListener(v -> {
            float rating = ratingBar.getRating();
            String comment = etComment.getText().toString().trim();

            if (rating == 0) {
                Toast.makeText(this, "Please provide a rating", Toast.LENGTH_SHORT).show();
                return;
            }

            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
            FirebaseFirestore db = FirebaseFirestore.getInstance();

            // Get user name for feedback
            db.collection("users").document(uid).get().addOnSuccessListener(doc -> {
                Feedback feedback = new Feedback();
                feedback.setCustomerId(uid);
                feedback.setCustomerName(doc.getString("name"));
                feedback.setOrderId(orderId);
                feedback.setRating(rating);
                feedback.setComment(comment);
                feedback.setTimestamp(System.currentTimeMillis());

                db.collection("feedback").add(feedback)
                    .addOnSuccessListener(ref -> {
                        Toast.makeText(this, "Thank you for your feedback!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            });
        });
    }
}
