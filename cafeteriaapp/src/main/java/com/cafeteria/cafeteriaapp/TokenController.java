package com.cafeteria.cafeteriaapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TokenController {

    // Display the token page with dynamic name and token number
    @GetMapping("/token")
    public String showTokenPage(
            @RequestParam(name = "name", required = false, defaultValue = "John Doe") String name,
            @RequestParam(name = "token", required = false, defaultValue = "12345") String tokenNumber,
            Model model) {
        model.addAttribute("name", name);
        model.addAttribute("tokenNumber", tokenNumber);
        return "token"; // Maps to 'token.html' Thymeleaf template
    }
}
