package com.ashray.restaurant.utils;

import com.ashray.restaurant.models.CartItem;
import java.util.ArrayList;
import java.util.List;

/**
 * Singleton cart manager to hold items across activities.
 */
public class CartManager {
    private static CartManager instance;
    private final List<CartItem> cartItems = new ArrayList<>();
    private int selectedTable = -1;

    private CartManager() {}

    public static synchronized CartManager getInstance() {
        if (instance == null) instance = new CartManager();
        return instance;
    }

    public void addItem(CartItem item) {
        // Check if item already exists, update quantity
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getMenuItemId().equals(item.getMenuItemId())) {
                cartItems.get(i).setQuantity(item.getQuantity());
                cartItems.get(i).setSpecialInstructions(item.getSpecialInstructions());
                return;
            }
        }
        cartItems.add(item);
    }

    public void removeItem(int position) {
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
        }
    }

    public List<CartItem> getCartItems() { return cartItems; }

    public double getTotal() {
        double total = 0;
        for (CartItem item : cartItems) total += item.getTotalPrice();
        return total;
    }

    public void clearCart() {
        cartItems.clear();
        selectedTable = -1;
    }

    public int getSelectedTable() { return selectedTable; }
    public void setSelectedTable(int table) { this.selectedTable = table; }
}
