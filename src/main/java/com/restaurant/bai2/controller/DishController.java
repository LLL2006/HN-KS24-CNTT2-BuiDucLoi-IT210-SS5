package com.restaurant.bai2.controller;

import com.restaurant.bai2.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai2")
public class DishController {

    private final DishService service;

    public DishController(DishService service) {
        this.service = service;
    }

    @GetMapping("/dishes")
    public String getDishes(Model model) {
        model.addAttribute("dishes", service.getAll());
        return "dish-list";
    }
}