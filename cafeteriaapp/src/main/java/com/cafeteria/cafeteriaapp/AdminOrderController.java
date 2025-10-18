package com.cafeteria.cafeteriaapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    // Show list of active orders to admin
    @GetMapping("/admin/orders")
    public String showOrders(HttpSession session, Model model) {
        String role = (String) session.getAttribute("role");
        if (!"admin".equals(role)) {
            return "redirect:/login"; // Redirect non-admin users
        }

        model.addAttribute("orders", orderService.getActiveOrders());
        return "admin_orders";  // Thymeleaf template name
    }

    // Handle serving (removal) of an order by ID
    @PostMapping("/admin/orders/serve")
    public String serveOrder(@RequestParam int orderId, HttpSession session) {
        String role = (String) session.getAttribute("role");
        if (!"admin".equals(role)) {
            return "redirect:/login"; // Secure endpoint for admins only
        }

        orderService.serveOrder(orderId);
        return "redirect:/admin/orders";
    }

    @GetMapping("/orders/status/{token}")
    @ResponseBody
    public boolean isOrderServed(@PathVariable String token) {
        // The order is served if it does NOT exist in active orders
        boolean isServed = orderService.getActiveOrders()
                                        .stream()
                                        .noneMatch(order -> order.getToken().equals(token));
        return isServed;
    }

}
