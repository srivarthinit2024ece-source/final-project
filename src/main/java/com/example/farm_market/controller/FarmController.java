package com.example.farm_market.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class FarmController {
    @GetMapping("/")
    public String homePage() {
        return "farmmarket";
    }


    @GetMapping("/products")
    public String productsPage() {
        return "products";
    }


    @GetMapping("/users")
    public String usersPage() {
        return "users";
    }


    @GetMapping("/orders")
    public String ordersPage() {
        return "orders";
    }


    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               Model model) {
        // Add authentication logic here
        if(username.equals("admin") && password.equals("admin123")) {
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }

}
