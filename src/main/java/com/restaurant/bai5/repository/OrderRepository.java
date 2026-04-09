package com.restaurant.bai5.repository;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepository {

    private final List<Dish> dishes = List.of(
            new Dish(1L, "Pho", 30000, true),
        new Dish(2L, "Com rang", 25000, false),
        new Dish(3L, "Bun cha", 40000, true)
    );

    public List<Dish> findAll() {
        return dishes;
    }

    public Dish findById(int id) {
        return dishes.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }
}