package com.divij.order_inventory.controller;

import com.divij.order_inventory.dto.CreateOrderRequest;
import com.divij.order_inventory.entity.OrderEntity;
import com.divij.order_inventory.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public OrderEntity create(@Valid @RequestBody CreateOrderRequest req) {
        return orderService.createOrder(req);
    }

    @GetMapping("/{id}")
    public OrderEntity get(@PathVariable Long id) {
        return orderService.getOrder(id);
    }

    @PostMapping("/{id}/cancel")
    public OrderEntity cancel(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }
}
