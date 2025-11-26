package com.example.ofos.controller;

import com.example.ofos.entity.Order;
import com.example.ofos.entity.OrderStatus;
import com.example.ofos.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Place order (customer)
    @PostMapping("/place")
    public Order placeOrder(Authentication auth) {
        return orderService.placeOrder(auth.getName());
    }

    // My orders (customer)
    @GetMapping("/my-orders")
    public List<Order> userOrders(Authentication auth) {
        return orderService.getUserOrders(auth.getName());
    }

    // All orders (admin)
    @GetMapping("/all")
    public List<Order> allOrders() {
        return orderService.getAllOrders();
    }

    // Update order status (admin)
    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ) {
        return orderService.updateStatus(id, status);
    }
}