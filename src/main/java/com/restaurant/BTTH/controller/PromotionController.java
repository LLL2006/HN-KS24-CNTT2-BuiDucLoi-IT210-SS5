package com.restaurant.BTTH.controller;


import com.restaurant.BTTH.service.PromotionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PromotionController {

    private final PromotionService service;

    public PromotionController(PromotionService service) {
        this.service = service;
    }

    @GetMapping("/promotions")
    public String showPromotions(ModelMap model) {
        model.addAttribute("dishes", service.getPromotions());
        return "promotion-list";
    }
}