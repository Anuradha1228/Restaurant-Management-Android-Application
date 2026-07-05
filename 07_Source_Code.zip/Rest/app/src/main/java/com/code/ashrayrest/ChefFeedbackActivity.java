package com.code.ashrayrest;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class ChefFeedbackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef_feedback);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        displayFeedbacks();
    }

    private void displayFeedbacks() {
        LinearLayout container = findViewById(R.id.feedbackContainer);
        List<Feedback> list = FeedbackData.getFeedbackList(this);

        if (list.isEmpty()) {
            TextView tv = new TextView(this);
            tv.setText("No feedback yet.");
            tv.setTextColor(Color.parseColor("#888888"));
            tv.setPadding(16, 32, 16, 16);
            tv.setTextSize(15f);
            container.addView(tv);
            return;
        }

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
            tvUser.setTextColor(Color.parseColor("#FF6B35"));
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
            container.addView(card);
        }
    }
}
