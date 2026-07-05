package com.code.ashrayrest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class menu1 extends AppCompatActivity {

    LinearLayout btnStarters, btnMainCourse, btnSoup, btnSalads, btnRoti,
            btnRice, btnDesserts, btnBeverages, btnDal, btnChaat, btnThali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu1);
        WinInsets.apply(this);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnStarters   = findViewById(R.id.btnStarters);
        btnMainCourse = findViewById(R.id.btnMainCourse);
        btnSoup       = findViewById(R.id.btnSoup);
        btnSalads     = findViewById(R.id.btnSalads);
        btnRoti       = findViewById(R.id.btnRoti);
        btnRice       = findViewById(R.id.btnRice);
        btnDesserts   = findViewById(R.id.btnDesserts);
        btnBeverages  = findViewById(R.id.btnBeverages);
        btnDal        = findViewById(R.id.btnDal);
        btnChaat      = findViewById(R.id.btnChaat);
        btnThali      = findViewById(R.id.btnThali);

        openCategory(btnStarters,   starters.class);
        openCategory(btnMainCourse, main_course.class);
        openCategory(btnSoup,       soup.class);
        openCategory(btnSalads,     salads.class);
        openCategory(btnRoti,       roti.class);
        openCategory(btnRice,       rice.class);
        openCategory(btnDesserts,   desert.class);
        openCategory(btnBeverages,  beverage.class);
        openCategory(btnDal,        dal.class);
        openCategory(btnChaat,      chat.class);
        openCategory(btnThali,      thali.class);

        loadSpecialItems();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSpecialItems();
    }

    private void loadSpecialItems() {
        TextView tvLabel      = findViewById(R.id.tvSpecialLabel);
        RecyclerView recycler = findViewById(R.id.specialItemsRecycler);

        if (CartData.menuList.isEmpty()) {
            tvLabel.setVisibility(View.GONE);
            recycler.setVisibility(View.GONE);
            return;
        }

        tvLabel.setVisibility(View.VISIBLE);
        recycler.setVisibility(View.VISIBLE);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new MenuAdapter(CartData.menuList, item -> {
            CartData.cartList.add(new MenuItem(item.getName(), item.getPrice(),
                    item.getDescription(), item.getImageUrl(), item.getCategory()));
            Toast.makeText(this, item.getName() + " added to cart", Toast.LENGTH_SHORT).show();
        }));
    }

    private void openCategory(LinearLayout btn, Class<?> activityClass) {
        btn.setOnClickListener(v -> startActivity(new Intent(this, activityClass)));
    }
}
