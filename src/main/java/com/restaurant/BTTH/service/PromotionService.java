package com.restaurant.BTTH.service;


import com.restaurant.BTTH.model.Dish;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PromotionService {

    public List<Dish> getPromotions() {
        return List.of(
                new Dish(1, "Phở bò", 50000, 10),
                new Dish(2, "Bún chả", 40000, 25),
                new Dish(3, "Cơm rang", 35000, 30)
        );

        // Test bẫy dữ liệu:
        // return List.of();
    }
}
