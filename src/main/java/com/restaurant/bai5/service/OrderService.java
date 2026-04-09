package com.restaurant.bai5.service;

import com.restaurant.bai5.repository.OrderRepository;
import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public List<Dish> getMenu() {
        return repo.findAll();
    }

    public Dish getDish(int id) {
        return repo.findById(id);
    }

    public double calculateTotal(double price, int quantity) {
        return price * quantity;
    }

    public double calculateTax(double total) {
        return total * 0.1;
    }
}