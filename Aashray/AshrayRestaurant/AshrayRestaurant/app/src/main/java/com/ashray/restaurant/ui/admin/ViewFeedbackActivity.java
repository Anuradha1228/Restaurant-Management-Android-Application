package com.ashray.restaurant.ui.admin;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.FeedbackAdapter;
import com.ashray.restaurant.models.Feedback;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Admin screen to view all customer feedback.
 */
public class ViewFeedbackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_feedback);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvItems);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<Feedback> feedbackList = new ArrayList<>();
        FeedbackAdapter adapter = new FeedbackAdapter(feedbackList);
        rv.setAdapter(adapter);

        FirebaseFirestore.getInstance().collection("feedback")
            .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .get().addOnSuccessListener(snap -> {
                for (QueryDocumentSnapshot doc : snap) {
                    Feedback f = doc.toObject(Feedback.class);
                    feedbackList.add(f);
                }
                adapter.notifyDataSetChanged();
            });
    }
}
