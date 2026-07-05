package com.ashray.restaurant.adapters;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.models.ChatMessage;
import com.google.firebase.auth.FirebaseAuth;

import java.util.List;

/**
 * Chat adapter used for both AI chatbot and chef-admin chat.
 * Messages are aligned left/right based on sender.
 */
public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.VH> {

    private final List<ChatMessage> messages;

    public ChatAdapter(List<ChatMessage> messages) {
        this.messages = messages;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        ChatMessage msg = messages.get(position);
        h.tvMessage.setText(msg.getMessage());

        String currentUid = FirebaseAuth.getInstance().getCurrentUser() != null ?
            FirebaseAuth.getInstance().getCurrentUser().getUid() : "user";

        boolean isMe = msg.getSenderId().equals(currentUid) ||
            (!msg.isBot() && msg.getSenderId().equals("user"));

        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) h.tvMessage.getLayoutParams();
        if (isMe) {
            params.gravity = Gravity.END;
            h.tvMessage.setBackgroundResource(R.drawable.chat_bubble_user);
        } else {
            params.gravity = Gravity.START;
            h.tvMessage.setBackgroundResource(R.drawable.chat_bubble_bot);
        }
        h.tvMessage.setLayoutParams(params);
    }

    @Override public int getItemCount() { return messages.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvMessage;
        VH(View v) {
            super(v);
            tvMessage = v.findViewById(R.id.tvMessage);
        }
    }
}
