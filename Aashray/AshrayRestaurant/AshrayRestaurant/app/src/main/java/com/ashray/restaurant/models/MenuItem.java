package com.ashray.restaurant.models;

/**
 * Represents a food item on the menu.
 */
public class MenuItem {
    private String id;
    private String name;
    private String description;
    private double price;
    private String imageUrl;
    private String category;
    private boolean popular;

    public MenuItem() {}

    public MenuItem(String name, String description, double price, String imageUrl, String category, boolean popular) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.category = category;
        this.popular = popular;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public boolean isPopular() { return popular; }
    public void setPopular(boolean popular) { this.popular = popular; }
}
