package com.cafeteria.cafeteriaapp;

public class CartItem {
    private String name;
    private int price;
    private String imageUrl;
    private String details; // optional description
    private int quantity;

    public CartItem() {}

    public CartItem(String name, int price, String imageUrl, String details, int quantity) {
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
        this.details = details;
        this.quantity = quantity;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // toString() - optional, just for debugging
    @Override
    public String toString() {
        return "CartItem{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
