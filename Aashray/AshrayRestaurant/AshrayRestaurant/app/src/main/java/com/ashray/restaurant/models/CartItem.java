package com.ashray.restaurant.models;

/**
 * Represents an item added to the customer's cart.
 */
public class CartItem {
    private String menuItemId;
    private String name;
    private double price;
    private int quantity;
    private String specialInstructions;

    public CartItem() {}

    public CartItem(String menuItemId, String name, double price, int quantity, String specialInstructions) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.specialInstructions = specialInstructions;
    }

    public String getMenuItemId() { return menuItemId; }
    public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }

    public double getTotalPrice() { return price * quantity; }
}
