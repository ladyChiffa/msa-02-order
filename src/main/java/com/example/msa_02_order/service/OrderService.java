package com.example.msa_02_order.service;

import com.example.msa_02_order.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    public List<Order> getByUserId(String id) {
        return Arrays.asList(
                new Order("1", id, 20_000, "RUB", Arrays.asList("Квакушка голубая", "Медведь-хлопотун резиновый")),
                new Order("2", id, 130_000, "RUB", Arrays.asList("Балетки шипованные", "Светофор монохромный", "Спортивная шапка-ушанка"))
        );
    }
}
