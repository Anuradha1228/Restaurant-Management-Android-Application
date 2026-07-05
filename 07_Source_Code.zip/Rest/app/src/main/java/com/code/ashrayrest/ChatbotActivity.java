package com.code.ashrayrest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class ChatbotActivity extends AppCompatActivity {

    private static final String API_KEY   = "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";
    private static final String API_URL   = "https://api.anthropic.com/v1/messages";
    private static final String MODEL     = "claude-haiku-4-5-20251001";
    private static final String SYSTEM    = "You are Aashray AI, a friendly assistant for Aashray Restaurant — a pure vegetarian dining establishment. Help guests with menu recommendations, dietary questions, booking assistance, and general restaurant information. Keep replies concise and helpful.";

    private RecyclerView chatRecyclerView;
    private EditText etMessage;
    private View btnSend;
    private View typingIndicator;
    private TextView tvBotStatus;

    private final ArrayList<ChatMessage> messages = new ArrayList<>();
    private ChatAdapter adapter;
    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);
        WinInsets.apply(this);

        chatRecyclerView = findViewById(R.id.chatRecyclerView);
        etMessage        = findViewById(R.id.etMessage);
        btnSend          = findViewById(R.id.btnSend);
        typingIndicator  = findViewById(R.id.typingIndicator);
        tvBotStatus      = findViewById(R.id.tvBotStatus);

        adapter = new ChatAdapter(messages);
        LinearLayoutManager llm = new LinearLayoutManager(this);
        llm.setStackFromEnd(true);
        chatRecyclerView.setLayoutManager(llm);
        chatRecyclerView.setAdapter(adapter);

        // Welcome message
        addBotMessage("Namaste! I'm Aashray AI. How can I help you today? You can ask about our menu, reservations, or anything about the restaurant.");

        btnSend.setOnClickListener(v -> sendMessage());

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    private void sendMessage() {
        String text = etMessage.getText().toString().trim();
        if (text.isEmpty()) return;

        etMessage.setText("");
        addUserMessage(text);
        showTyping(true);

        callAnthropicApi(text);
    }

    private void callAnthropicApi(String userText) {
        try {
            // Build messages array from history (last 10 turns max)
            JSONArray msgArray = new JSONArray();
            int start = Math.max(0, messages.size() - 20);
            for (int i = start; i < messages.size(); i++) {
                ChatMessage m = messages.get(i);
                JSONObject msg = new JSONObject();
                msg.put("role", m.getType() == ChatMessage.TYPE_USER ? "user" : "assistant");
                msg.put("content", m.getText());
                msgArray.put(msg);
            }

            JSONObject body = new JSONObject();
            body.put("model", MODEL);
            body.put("max_tokens", 512);
            body.put("system", SYSTEM);
            body.put("messages", msgArray);

            RequestBody reqBody = RequestBody.create(
                    body.toString(),
                    MediaType.get("application/json; charset=utf-8")
            );

            Request request = new Request.Builder()
                    .url(API_URL)
                    .header("x-api-key", API_KEY)
                    .header("anthropic-version", "2023-06-01")
                    .header("content-type", "application/json")
                    .post(reqBody)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(@NonNull Call call, @NonNull IOException e) {
                    runOnUiThread(() -> {
                        showTyping(false);
                        addBotMessage("Sorry, I couldn't connect. Please check your internet and try again.");
                    });
                }

                @Override
                public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                    String responseBody = response.body() != null ? response.body().string() : "";
                    runOnUiThread(() -> {
                        showTyping(false);
                        try {
                            JSONObject json = new JSONObject(responseBody);
                            if (!response.isSuccessful()) {
                                String errMsg = json.optString("error", "Unknown error");
                                addBotMessage("Error: " + errMsg);
                                return;
                            }
                            JSONArray content = json.getJSONArray("content");
                            String reply = content.getJSONObject(0).getString("text");
                            addBotMessage(reply.trim());
                        } catch (Exception e) {
                            addBotMessage("I had trouble parsing the response. Please try again.");
                        }
                    });
                }
            });

        } catch (Exception e) {
            showTyping(false);
            Toast.makeText(this, "Error building request", Toast.LENGTH_SHORT).show();
        }
    }

    private void addUserMessage(String text) {
        messages.add(new ChatMessage(text, ChatMessage.TYPE_USER));
        adapter.notifyItemInserted(messages.size() - 1);
        chatRecyclerView.scrollToPosition(messages.size() - 1);
    }

    private void addBotMessage(String text) {
        messages.add(new ChatMessage(text, ChatMessage.TYPE_BOT));
        adapter.notifyItemInserted(messages.size() - 1);
        chatRecyclerView.scrollToPosition(messages.size() - 1);
    }

    private void showTyping(boolean show) {
        typingIndicator.setVisibility(show ? View.VISIBLE : View.GONE);
        tvBotStatus.setText(show ? "Typing..." : "Online");
        btnSend.setEnabled(!show);
    }

    // ---- Inner adapter ----
    private static class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        private final ArrayList<ChatMessage> messages;

        ChatAdapter(ArrayList<ChatMessage> messages) {
            this.messages = messages;
        }

        @Override
        public int getItemViewType(int position) {
            return messages.get(position).getType();
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            if (viewType == ChatMessage.TYPE_USER) {
                View v = inflater.inflate(R.layout.item_chat_user, parent, false);
                return new UserVH(v);
            } else {
                View v = inflater.inflate(R.layout.item_chat_bot, parent, false);
                return new BotVH(v);
            }
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            ChatMessage msg = messages.get(position);
            if (holder instanceof UserVH) {
                ((UserVH) holder).tvMessage.setText(msg.getText());
            } else {
                ((BotVH) holder).tvMessage.setText(msg.getText());
            }
        }

        @Override
        public int getItemCount() { return messages.size(); }

        static class UserVH extends RecyclerView.ViewHolder {
            TextView tvMessage;
            UserVH(@NonNull View v) {
                super(v);
                tvMessage = v.findViewById(R.id.tvMessage);
            }
        }

        static class BotVH extends RecyclerView.ViewHolder {
            TextView tvMessage;
            BotVH(@NonNull View v) {
                super(v);
                tvMessage = v.findViewById(R.id.tvMessage);
            }
        }
    }
}
