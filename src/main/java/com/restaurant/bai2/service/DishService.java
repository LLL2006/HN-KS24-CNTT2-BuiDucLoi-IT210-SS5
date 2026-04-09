package com.restaurant.bai2.service;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DishService {

    public List<Dish> getAll() {
        List<Dish> list = new ArrayList<>();

        list.add(new Dish(1L, "Pho", 30000, true));
        list.add(new Dish(2L, "Com rang", 25000, false));
        list.add(new Dish(3L, "Bun cha", 40000, true));

        return list;
    }
}