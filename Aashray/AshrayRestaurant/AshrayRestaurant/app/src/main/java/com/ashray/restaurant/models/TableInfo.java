package com.ashray.restaurant.models;

/**
 * Represents a restaurant table.
 */
public class TableInfo {
    private String id;
    private int tableNumber;
    private int capacity;
    private boolean available;
    private String bookedBy; // customer UID, null if available

    public TableInfo() {}

    public TableInfo(int tableNumber, int capacity, boolean available) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.available = available;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String getBookedBy() { return bookedBy; }
    public void setBookedBy(String bookedBy) { this.bookedBy = bookedBy; }
}
