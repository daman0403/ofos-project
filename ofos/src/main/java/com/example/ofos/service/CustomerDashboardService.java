package com.example.ofos.service;

import com.example.ofos.dto.CustomerDashboardDTO;
import com.example.ofos.entity.Order;
import com.example.ofos.entity.OrderItem;
import com.example.ofos.entity.User;
import com.example.ofos.repository.OrderRepository;
import com.example.ofos.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerDashboardService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;

    public CustomerDashboardDTO getDashboard(String email) {

        // Fetch user by email
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Fetch all orders of that user
        List<Order> orders = orderRepo.findByUser(user);

        CustomerDashboardDTO dto = new CustomerDashboardDTO();

        dto.setTotalOrders(orders.size());
        dto.setTotalSpending(
                orders.stream().mapToDouble(Order::getTotalAmount).sum()
        );

        dto.setActiveOrders(
                orders.stream()
                        .filter(o -> !o.getStatus().name().equals("DELIVERED"))
                        .count()
        );

        dto.setRecentItems(
                orders.stream()
                        .flatMap(o -> o.getItems().stream())
                        .sorted(Comparator.comparing(OrderItem::getId).reversed())
                        .limit(5)
                        .map(i -> i.getFood().getName())
                        .collect(Collectors.toList())
        );

        dto.setFavoriteRestaurant(
                orders.stream()
                        .flatMap(o -> o.getItems().stream())
                        .collect(Collectors.groupingBy(
                                i -> i.getFood().getRestaurant().getName(),
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("No orders yet")
        );

        return dto;
    }
}