package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.AdminDishService;
import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {
    private final AdminDishService service;

    public AdminDishController(AdminDishService service) {
        this.service = service;
    }

    @GetMapping("/dishes")
    public String list(Model model) {
        model.addAttribute("dishes", service.getAll());
        return "dish-list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        Dish dish = service.findById(id);

        if (dish == null) {
            model.addAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}
