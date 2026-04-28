package com.boldtech.logistics.controller;

import com.boldtech.logistics.dto.CreateOrderRequest;
import com.boldtech.logistics.entity.OrderStatus;
import com.boldtech.logistics.entity.TransportOrder;
import com.boldtech.logistics.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orders;

    public OrderController(OrderService orders) {
        this.orders = orders;
    }

    @GetMapping
    public List<TransportOrder> findAll() {
        return orders.findAll();
    }

    @PostMapping
    public TransportOrder create(@Valid @RequestBody CreateOrderRequest request) {
        return orders.create(request);
    }

    @PatchMapping("/{id}/status")
    public TransportOrder updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orders.updateStatus(id, status);
    }
}
