package com.code.ashrayrest;

import java.util.ArrayList;

public class CartData {

    public static ArrayList<MenuItem> cartList = new ArrayList<>();
    public static ArrayList<MenuItem> menuList = new ArrayList<>();

    public static int tablePrice = 0; // ⭐ added

    public static void addItem(String name, int price, int imageResId) {
        cartList.add(new MenuItem(name, price, imageResId));
    }

    public static void setTablePrice(int price) {  // ⭐ added
        tablePrice = price;
    }

    public static int getTotalAmount() {
        int total = 0;
        for (MenuItem item : cartList) {
            total += item.getPrice() * item.getQuantity();
        }
        return total + tablePrice;  // ⭐ FIX
    }

    public static void clearCart() {
        cartList.clear();
        tablePrice = 0;    // optional but recommended
    }
}
