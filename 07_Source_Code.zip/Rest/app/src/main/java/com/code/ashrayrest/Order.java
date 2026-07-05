package com.code.ashrayrest;

import java.util.ArrayList;

public class Order {

    private String customerName;
    private String paymentMethod;
    private ArrayList<MenuItem> items;
    private int totalAmount;
    private int tablePrice;

    private String status = "Pending";
    private String specialInstructions = "";

    // Constructor without address
    public Order(String customerName, String paymentMethod,
                 ArrayList<MenuItem> items, int totalAmount, int tablePrice) {
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
        this.items = items != null ? items : new ArrayList<>();
        this.totalAmount = totalAmount;
        this.tablePrice = tablePrice;
    }

    public int getFinalAmount() { return totalAmount + tablePrice; }

    // getters
    public String getCustomerName() { return customerName; }
    public String getPaymentMethod() { return paymentMethod; }
    public ArrayList<MenuItem> getItems() { return items; }
    public int getTotalAmount() { return totalAmount; }
    public int getTablePrice() { return tablePrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String s) { this.specialInstructions = s; }
}
