package com.cafeteria.cafeteriaapp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private List<Order> activeOrders = new ArrayList<>();
    private int nextId = 1;

    // Retrieve all active orders
    public List<Order> getActiveOrders() {
        return activeOrders;
    }

    // Add a new order to the active orders list
    public void addOrder(String token, String studentName, List<CartItem> items) {
        Order order = new Order(nextId++, token, studentName, items);
        activeOrders.add(order);
    }

    // Serve (remove) an order by ID
    public void serveOrder(int orderId) {
        activeOrders.removeIf(order -> order.getId() == orderId);
    }
}

