package com.ashray.restaurant.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.Feedback;

import java.util.List;

/**
 * Adapter for displaying customer feedback in admin view.
 */
public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.VH> {

    private final List<Feedback> feedbackList;

    public FeedbackAdapter(List<Feedback> feedbackList) {
        this.feedbackList = feedbackList;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_feedback, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Feedback f = feedbackList.get(position);
        h.tvUser.setText(f.getCustomerName());
        h.tvComment.setText(f.getComment());
        h.ratingBar.setRating(f.getRating());
    }

    @Override public int getItemCount() { return feedbackList.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvUser, tvComment;
        RatingBar ratingBar;
        VH(View v) {
            super(v);
            tvUser = v.findViewById(R.id.tvFeedbackUser);
            tvComment = v.findViewById(R.id.tvFeedbackComment);
            ratingBar = v.findViewById(R.id.ratingBar);
        }
    }
}
