package com.ashray.restaurant.ui.customer;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ashray.restaurant.R;
import com.ashray.restaurant.adapters.ChatAdapter;
import com.ashray.restaurant.models.ChatMessage;
import com.ashray.restaurant.utils.ChatbotEngine;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

/**
 * AI chatbot that recommends food based on user preferences.
 * Uses rule-based logic via ChatbotEngine.
 */
public class ChatbotActivity extends AppCompatActivity {

    private RecyclerView rvChat;
    private ChatAdapter adapter;
    private List<ChatMessage> messages = new ArrayList<>();
    private ChatbotEngine chatbot = new ChatbotEngine();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        rvChat = findViewById(R.id.rvChat);
        rvChat.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ChatAdapter(messages);
        rvChat.setAdapter(adapter);

        TextInputEditText etMessage = findViewById(R.id.etMessage);

        // Welcome message
        addBotMessage(chatbot.getResponse("hello"));

        findViewById(R.id.btnSend).setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                addUserMessage(text);
                etMessage.setText("");

                // Get bot response
                String response = chatbot.getResponse(text);
                addBotMessage(response);
            }
        });
    }

    private void addUserMessage(String text) {
        ChatMessage msg = new ChatMessage("user", "You", text, System.currentTimeMillis());
        msg.setBot(false);
        messages.add(msg);
        adapter.notifyItemInserted(messages.size() - 1);
        rvChat.scrollToPosition(messages.size() - 1);
    }

    private void addBotMessage(String text) {
        ChatMessage msg = new ChatMessage("bot", "Ashray AI", text, System.currentTimeMillis());
        msg.setBot(true);
        messages.add(msg);
        adapter.notifyItemInserted(messages.size() - 1);
        rvChat.scrollToPosition(messages.size() - 1);
    }
}
