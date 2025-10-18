package com.cafeteria.cafeteriaapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(
        @RequestParam String role,
        @RequestParam(required = false) String studentName,
        @RequestParam(required = false) String adminPassword,
        HttpSession session,
        Model model) {
        
        if ("admin".equals(role)) {
            if ("admin123".equals(adminPassword)) {
                session.setAttribute("role", "admin");
                return "redirect:/admin/orders";
            }
            model.addAttribute("error", "Wrong admin password");
            return "login";
        } else if ("student".equals(role)) {
            if (studentName != null && !studentName.trim().isEmpty()) {
                session.setAttribute("role", "student");
                session.setAttribute("name", studentName);
                return "redirect:/menu";
            }
            model.addAttribute("error", "Please enter your name");
            return "login";
        }
        model.addAttribute("error", "Please select a role");
        return "login";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
