package com.cafeteria.cafeteriaapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MenuController {

    @GetMapping("/menu")
    public String menu(Model model) {
        List<Item> tiffin = List.of(
            new Item("Idly", 30, "/images/idli.jpg"),
            new Item("Dosa", 50, "/images/dosa.jpg"),
            new Item("Vada", 40, "/images/vada.jpg"),
            new Item("Puri", 45, "/images/puri.webp"),
            new Item("Pongal", 50, "/images/pongal.webp")
        );

         List<Item> pizza = List.of(
            new Item("Veg Sandwich", 50, "/images/sandwich.jpg"),
            new Item("Chicken Wrap", 70, "/images/wrap.jpg"),
            new Item("Cheese Pizza", 60, "/images/pizza.webp"),
            new Item("Burger", 80, "/images/burger.jpg"),
            new Item("Samosa", 20, "/images/samosa.jpg")
        );

        List<Item> noodles = List.of(
            new Item("Veg Fried Rice", 80, "/images/veg_rice.webp"),
            new Item("Chicken Fried Rice", 100, "/images/chicken_rice.jpg"),
            new Item("Veg noodles", 80, "/images/veg_noodles.jpg"),
            new Item("Chicken noodles", 100, "/images/chicken_noodles.jpg")
        );

        List<Item> parotta = List.of(
            new Item("Parotta", 30, "/images/parotta.jpg"),
            new Item("Chicken Kothu", 50, "/images/chicken_kothu.jpg"),
            new Item("Chilly Parotta", 40, "/images/chilly_parotta.webp")
        );

        List<Item> coffee = List.of(
            new Item("Coffee", 20, "/images/coffee.jpg"),
            new Item("Lemon Juice", 15, "/images/lemon_juice.jpg"),
            new Item("Watermelon Juice", 15, "/images/water_juice.jpg"),
            new Item("Softy Icecream", 25, "/images/softy.jpg")
        );

        model.addAttribute("tiffin", tiffin);
        model.addAttribute("pizza", pizza);
        model.addAttribute("noodles", noodles);
        model.addAttribute("parotta", parotta);
        model.addAttribute("coffee", coffee);

        return "menu";
    }
}
