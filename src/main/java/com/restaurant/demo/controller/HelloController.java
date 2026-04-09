package com.restaurant.demo.controller;

import com.restaurant.demo.model.entity.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping({"/", "/hello"})
public class HelloController {
    @GetMapping
    public String hello(Model model) {
        model.addAttribute("name", "Nguyễn Văn Cường");

        List<String> list = new ArrayList<String>();
        list.add("Hôm nay là thứ năm");
        list.add("Ngày mai là thứ sáu");
        list.add("Ngày kia thứ bảy được nghỉ");
        list.add("Ngày kìa chủ nhật cũng được nghỉ");

        model.addAttribute("list", list);
        return "home";
    }

    @GetMapping("/product-lists")
    public String productLists(Model model) {
        List<Product> list = new ArrayList<Product>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            list.add(new Product(1,"Máy tính","Dell",2024, sdf.parse("25/12/2025"),15000000D));
            list.add(new Product(2,"Tivi","Sam Sung",2025, sdf.parse("10/08/2026"),10000000D));
            list.add(new Product(3,"Tủ lạnh","Sanyo",2025, sdf.parse("05/04/2026"), 8000000D));
            list.add(new Product(4,"Bàn là","Panasonic",2024, sdf.parse("11/07/2025"),300000D));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        model.addAttribute("list", list);
        return "product-lists";
    }
}