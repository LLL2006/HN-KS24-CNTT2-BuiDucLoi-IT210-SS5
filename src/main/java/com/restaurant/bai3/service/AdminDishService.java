package com.restaurant.bai3.service;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {

    public List<Dish> getAll() {
        List<Dish> list = new ArrayList<>();

        list.add(new Dish(1L, "Pho", 30000, true));
        list.add(new Dish(2L, "Com rang", 25000, false));
        list.add(new Dish(3L, "Bun cha", 40000, true));

        return list;
    }

    public Dish findById(Long id) {
        return getAll().stream().filter(dish -> dish.getId().equals(id)).findFirst().orElse(null);
    }
}