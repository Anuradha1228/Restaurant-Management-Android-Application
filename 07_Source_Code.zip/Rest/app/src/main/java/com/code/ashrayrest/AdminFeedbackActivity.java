package com.code.ashrayrest;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class AdminFeedbackActivity extends AppCompatActivity {

    private LinearLayout feedbackContainer;
    private BottomNavigationView bottomNav;
    private Button btnDeleteAll; // Add this

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_feedback);
        WinInsets.applyWithBottomNav(this, R.id.bottomNavAdmin);

        feedbackContainer = findViewById(R.id.feedbackContainer);
        bottomNav = findViewById(R.id.bottomNavAdmin);
        /*btnDeleteAll = findViewById(R.id.btnDeleteAllFeedback); // Initialize button*/

        displayFeedbacks();
        setupBottomNav();
        /*setupDeleteButton(); */
    }

    private void displayFeedbacks() {
        List<Feedback> list = FeedbackData.getFeedbackList(this);

        for (Feedback fb : list) {

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(24, 24, 24, 24);
            card.setBackgroundResource(R.drawable.feedback_card_bg);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 24);
            card.setLayoutParams(params);

            TextView tvUser = new TextView(this);
            tvUser.setText("User: " + fb.getUserName());
            tvUser.setTextColor(Color.parseColor("#FF5722"));
            tvUser.setTextSize(16);

            RatingBar rb = new RatingBar(this, null, androidx.appcompat.R.attr.ratingBarStyleSmall);
            rb.setNumStars(5);
            rb.setStepSize(1f);
            rb.setRating(fb.getRating());
            rb.setIsIndicator(true);
            rb.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));

            rb.setProgressTintList(android.content.res.ColorStateList.valueOf(0xFFFFD700));
            rb.setSecondaryProgressTintList(android.content.res.ColorStateList.valueOf(0xFFFFD700));
            rb.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFDDDDDD));
            rb.setScaleX(1.2f);
            rb.setScaleY(1.2f);

            TextView tvComment = new TextView(this);
            tvComment.setText("Comment: " + fb.getComment());
            tvComment.setTextColor(Color.DKGRAY);

            card.addView(tvUser);
            card.addView(rb);
            card.addView(tvComment);

            feedbackContainer.addView(card);
        }
    }

    private void setupBottomNav() {
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                return true;
            } else if (id == R.id.nav_orders) {
                startActivity(new Intent(this, OrdersActivity.class));
                return true;
            } else if (id == R.id.nav_menu) {
                startActivity(new Intent(this, MenuManagement.class));
                return true;
            } else if (id == R.id.nav_chef) {
                startActivity(new Intent(this, page1.class));
                return true;
            } else if (id == R.id.nav_feedback) {
                return true;
            }
            return false;
        });
        bottomNav.setSelectedItemId(R.id.nav_feedback);
    }

    /*private void setupDeleteButton() {
        btnDeleteAll.setOnClickListener(v -> {
            // Delete all feedback from DB
            FeedbackDBHelper dbHelper = new FeedbackDBHelper(this);
            dbHelper.deleteAllFeedbacks();

            // Clear the UI
            feedbackContainer.removeAllViews();

            Toast.makeText(this, "All feedback deleted!", Toast.LENGTH_SHORT).show();
        });
    }*/
}