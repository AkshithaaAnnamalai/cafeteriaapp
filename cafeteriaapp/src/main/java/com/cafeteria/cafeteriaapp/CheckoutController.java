package com.cafeteria.cafeteriaapp;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Controller
public class CheckoutController {

    private static final Map<String, Integer> PRICE_MAP;
    private static final Map<String, String> IMAGE_MAP;

    static {
        Map<String, Integer> priceMap = new HashMap<>();
        priceMap.put("Idly", 30);
        priceMap.put("Dosa", 50);
        priceMap.put("Vada", 40);
        priceMap.put("Puri", 45);
        priceMap.put("Pongal", 50);
        priceMap.put("Veg Sandwich", 50);
        priceMap.put("Chicken Wrap", 70);
        priceMap.put("Cheese Pizza", 60);
        priceMap.put("Burger", 80);
        priceMap.put("Samosa", 20);
        priceMap.put("Veg Fried Rice", 80);
        priceMap.put("Chicken Fried Rice", 100);
        priceMap.put("Veg noodles", 80);
        priceMap.put("Chicken noodles", 100);
        priceMap.put("Parotta", 30);
        priceMap.put("Chicken Kothu", 50);
        priceMap.put("Chilly Parotta", 40);
        priceMap.put("Coffee", 20);
        priceMap.put("Lemon Juice", 15);
        priceMap.put("Watermelon Juice", 15);
        priceMap.put("Softy Icecream", 25);
        PRICE_MAP = Collections.unmodifiableMap(priceMap);

        Map<String, String> imageMap = new HashMap<>();
        imageMap.put("Idly", "/images/idli.jpg");
        imageMap.put("Dosa", "/images/dosa.jpg");
        imageMap.put("Vada", "/images/vada.jpg");
        imageMap.put("Puri", "/images/puri.webp");
        imageMap.put("Pongal", "/images/pongal.webp");
        imageMap.put("Veg Sandwich", "/images/sandwich.jpg");
        imageMap.put("Chicken Wrap", "/images/wrap.jpg");
        imageMap.put("Cheese Pizza", "/images/pizza.webp");
        imageMap.put("Burger", "/images/burger.jpg");
        imageMap.put("Samosa", "/images/samosa.jpg");
        imageMap.put("Veg Fried Rice", "/images/veg_rice.webp");
        imageMap.put("Chicken Fried Rice", "/images/chicken_rice.jpg");
        imageMap.put("Veg noodles", "/images/veg_noodles.jpg");
        imageMap.put("Chicken noodles", "/images/chicken_noodles.jpg");
        imageMap.put("Parotta", "/images/parotta.jpg");
        imageMap.put("Chicken Kothu", "/images/chicken_kothu.jpg");
        imageMap.put("Chilly Parotta", "/images/chilly_parotta.webp");
        imageMap.put("Coffee", "/images/coffee.jpg");
        imageMap.put("Lemon Juice", "/images/lemon_juice.jpg");
        imageMap.put("Watermelon Juice", "/images/water_juice.jpg");
        imageMap.put("Softy Icecream", "/images/softy.jpg");
        IMAGE_MAP = Collections.unmodifiableMap(imageMap);
    }

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public String processCheckoutSelections(@RequestParam List<String> selection, HttpSession session) {
        List<CartItem> cartItems = new ArrayList<>();

        for (String s : selection) {
            String[] parts = s.split("::");
            String itemName = parts[0];
            int qty = 0;
            try {
                qty = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                qty = 0;
            }

            if (qty > 0) {
                Integer price = PRICE_MAP.get(itemName);
                String imageUrl = IMAGE_MAP.getOrDefault(itemName, "/images/default.jpg");
                if (price != null) {
                    cartItems.add(new CartItem(itemName, price, imageUrl, "", qty));
                }
            }
        }

        if (cartItems.isEmpty()) {
            return "redirect:/menu";
        }

        session.setAttribute("cart", cartItems);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<CartItem> cartItems = (List<CartItem>) session.getAttribute("cart");

        if (cartItems == null || cartItems.isEmpty()) {
            return "redirect:/menu";
        }

        int subtotal = cartItems.stream().mapToInt(i -> i.getPrice() * i.getQuantity()).sum();
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("total", subtotal);

        String username = (String) session.getAttribute("name");
        model.addAttribute("username", username);

        return "checkout";
    }

    @PostMapping("/token")
    public String confirmOrder(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<CartItem> cartItems = (List<CartItem>) session.getAttribute("cart");

        if (cartItems == null || cartItems.isEmpty()) {
            return "redirect:/menu";
        }

        String username = (String) session.getAttribute("name");
        if (username == null) {
            return "redirect:/login";
        }

        // Generate a 3-digit token number between 100 and 999
        Random random = new Random();
        int tokenNum = 100 + random.nextInt(900);
        String token = String.valueOf(tokenNum);

        // Add order to order service for admin tracking
        orderService.addOrder(token, username, cartItems);

        // Clear cart after placing order
        session.removeAttribute("cart");

        model.addAttribute("token", token);
        model.addAttribute("username", username);

        return "token";
    }
}
