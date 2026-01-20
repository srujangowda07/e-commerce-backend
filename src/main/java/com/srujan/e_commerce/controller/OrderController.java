package com.srujan.e_commerce.controller;

import com.srujan.e_commerce.dto.CreateOrderRequest;
import com.srujan.e_commerce.model.Order;
import com.srujan.e_commerce.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody CreateOrderRequest request) {
        return service.createOrder(request.getUserId());
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable String id) {
        return service.getOrder(id);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable String userId) {
        return service.getOrdersByUser(userId);
    }
}


