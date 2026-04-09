package com.restaurant.bai5.controller;

import com.restaurant.bai5.service.OrderService;
import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai5")
public class DishDetailController {

    private final OrderService service;

    public DishDetailController(OrderService service) {
        this.service = service;
    }

    @GetMapping("/menu")
    public String menu(Model model) {
        model.addAttribute("dishes", service.getMenu());
        return "menu";
    }

    @GetMapping("/dish/{id}")
    public String detail(@PathVariable("id") int id, Model model) {

        Dish dish = service.getDish(id);

        if (dish == null) {
            model.addAttribute("error", "Món ăn không tồn tại");
            return "redirect:/bai5/menu";
        }

        model.addAttribute("dish", dish);
        return "dish-detail";
    }
}