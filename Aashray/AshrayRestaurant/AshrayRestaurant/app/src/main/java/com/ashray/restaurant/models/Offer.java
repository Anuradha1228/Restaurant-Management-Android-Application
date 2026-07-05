package com.ashray.restaurant.models;

/**
 * Represents a discount/offer.
 */
public class Offer {
    private String id;
    private String title;
    private String description;
    private String discount; // e.g. "20% OFF"

    public Offer() {}

    public Offer(String title, String description, String discount) {
        this.title = title;
        this.description = description;
        this.discount = discount;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDiscount() { return discount; }
    public void setDiscount(String discount) { this.discount = discount; }
}
