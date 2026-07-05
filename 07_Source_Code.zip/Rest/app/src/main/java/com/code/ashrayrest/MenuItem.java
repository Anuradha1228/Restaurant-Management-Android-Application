package com.code.ashrayrest;

import java.io.Serializable;

public class MenuItem implements Serializable {

    private String name;
    private int price;
    private int quantity;
    private int imageRes;
    private String description;
    private String imageUrl;
    private String category;

    // Full constructor (admin-managed items)
    public MenuItem(String name, int price, String description, String imageUrl, String category) {
        this.name        = name;
        this.price       = price;
        this.description = description != null ? description : "";
        this.imageUrl    = imageUrl != null ? imageUrl : "";
        this.category    = category != null ? category : "";
        this.imageRes    = 0;
        this.quantity    = 1;
    }

    // Legacy constructor (hardcoded food category items)
    public MenuItem(String name, int price, int imageRes) {
        this.name     = name;
        this.price    = price;
        this.imageRes = imageRes;
        this.quantity = 1;
        this.description = "";
        this.imageUrl    = "";
        this.category    = "";
    }

    public String getName()        { return name; }
    public int    getPrice()       { return price; }
    public int    getQuantity()    { return quantity; }
    public int    getImageRes()    { return imageRes; }
    public String getDescription() { return description; }
    public String getImageUrl()    { return imageUrl; }
    public String getCategory()    { return category; }

    public void setName(String name)           { this.name = name; }
    public void setPrice(int price)            { this.price = price; }
    public void setQuantity(int quantity)      { this.quantity = quantity; }
    public void setImageRes(int imageRes)      { this.imageRes = imageRes; }
    public void setDescription(String d)       { this.description = d; }
    public void setImageUrl(String url)        { this.imageUrl = url; }
    public void setCategory(String category)   { this.category = category; }

    public void increaseQuantity() { this.quantity++; }
    public void decreaseQuantity() { if (this.quantity > 1) this.quantity--; }
}
