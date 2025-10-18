package com.cafeteria.cafeteriaapp;

import java.util.List;

public class Order {
    private int id;              // unique order ID
    private String token;        // token number string
    private String studentName;  // student who placed the order
    private List<CartItem> items; // list of ordered items

    public Order() {}

    public Order(int id, String token, String studentName, List<CartItem> items) {
        this.id = id;
        this.token = token;
        this.studentName = studentName;
        this.items = items;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
}

