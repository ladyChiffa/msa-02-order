package com.example.msa_02_order.controller;

import com.example.msa_02_order.model.Order;
import com.example.msa_02_order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/by-user/{id}")
    public List<Order> getProductById(@PathVariable String id) {
        return orderService.getByUserId(id);
    }
}
