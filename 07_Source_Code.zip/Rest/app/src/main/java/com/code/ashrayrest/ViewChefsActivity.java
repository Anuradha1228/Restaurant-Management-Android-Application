package com.code.ashrayrest;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Map;

public class ViewChefsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_chefs);
        WinInsets.apply(this);

        RecyclerView rv = findViewById(R.id.chefsRecyclerView);
        TextView tvEmpty = findViewById(R.id.tvNoChefsMessage);
        rv.setLayoutManager(new LinearLayoutManager(this));

        Map<String, JSONObject> allChefs = ChefData.getAllChefs(this);

        if (allChefs.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
            return;
        }

        ArrayList<JSONObject> chefList = new ArrayList<>(allChefs.values());
        rv.setAdapter(new ChefsAdapter(chefList));
    }

    private static class ChefsAdapter extends RecyclerView.Adapter<ChefsAdapter.VH> {
        private final ArrayList<JSONObject> chefs;

        ChefsAdapter(ArrayList<JSONObject> chefs) {
            this.chefs = chefs;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_chef_card, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH h, int position) {
            try {
                JSONObject c = chefs.get(position);
                String name = c.optString("name", "-");
                h.tvName.setText(name);
                h.tvPhone.setText("Phone: " + c.optString("phone", "-"));
                h.tvUsername.setText("Username: " + c.optString("username", "-"));
                h.tvPassword.setText("Password: ••••••");
                if (h.tvInitial != null && !name.isEmpty() && !"-".equals(name)) {
                    h.tvInitial.setText(String.valueOf(name.charAt(0)).toUpperCase());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public int getItemCount() { return chefs.size(); }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvName, tvPhone, tvUsername, tvPassword, tvInitial;
            VH(@NonNull View v) {
                super(v);
                tvName     = v.findViewById(R.id.tvChefName);
                tvPhone    = v.findViewById(R.id.tvChefPhone);
                tvUsername = v.findViewById(R.id.tvChefUsername);
                tvPassword = v.findViewById(R.id.tvChefPassword);
                tvInitial  = v.findViewById(R.id.tvChefInitial);
            }
        }
    }
}
