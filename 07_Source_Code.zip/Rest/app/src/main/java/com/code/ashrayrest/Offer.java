package com.code.ashrayrest;

public class Offer {
    private String title;
    private String description;
    private int discountPercent;

    public Offer(String title, String description, int discountPercent) {
        this.title = title;
        this.description = description;
        this.discountPercent = discountPercent;
    }

    public String getTitle()       { return title; }
    public String getDescription() { return description; }
    public int getDiscountPercent(){ return discountPercent; }
}
