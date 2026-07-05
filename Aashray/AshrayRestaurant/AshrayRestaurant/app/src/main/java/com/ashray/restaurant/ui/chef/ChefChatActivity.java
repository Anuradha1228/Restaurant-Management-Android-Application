package com.ashray.restaurant.ui.chef;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.ChatAdapter;
import com.ashray.restaurant.models.ChatMessage;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Chat between chef and admin.
 */
public class ChefChatActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private RecyclerView rvMessages;
    private ChatAdapter adapter;
    private List<ChatMessage> messages = new ArrayList<>();
    private ListenerRegistration listener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef_chat);

        db = FirebaseFirestore.getInstance();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        rvMessages = findViewById(R.id.rvMessages);
        rvMessages.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ChatAdapter(messages);
        rvMessages.setAdapter(adapter);

        TextInputEditText etMessage = findViewById(R.id.etMessage);

        // Listen for messages in real-time
        listener = db.collection("chats")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener((snap, err) -> {
                if (snap != null) {
                    messages.clear();
                    for (QueryDocumentSnapshot doc : snap) {
                        ChatMessage msg = doc.toObject(ChatMessage.class);
                        messages.add(msg);
                    }
                    adapter.notifyDataSetChanged();
                    if (!messages.isEmpty()) rvMessages.scrollToPosition(messages.size() - 1);
                }
            });

        findViewById(R.id.btnSend).setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
                ChatMessage msg = new ChatMessage(uid, "Chef", text, System.currentTimeMillis());
                db.collection("chats").add(msg);
                etMessage.setText("");
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (listener != null) listener.remove();
    }
}
