package com.code.ashrayrest;

import java.util.ArrayList;

public class OrderData {

    private static ArrayList<Order> orderList = new ArrayList<>();
    private static Order lastOrder = null;

    // Add a new order
    public static void addOrder(Order order) {
        orderList.add(order);
        lastOrder = order;
    }

    public static Order getLastOrder() { return lastOrder; }

    // Get all orders
    public static ArrayList<Order> getAllOrders() {
        return orderList;
    }

    // Optional: clear orders
    public static void clearOrders() {
        orderList.clear();
    }
}
