package com.example.ofos.service;

import com.example.ofos.dto.AdminDashboardDTO;
import com.example.ofos.entity.Order;
import com.example.ofos.entity.Restaurant;
import com.example.ofos.repository.OrderRepository;
import com.example.ofos.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final OrderRepository orderRepo;
    private final RestaurantRepository restaurantRepo;

    public AdminDashboardDTO getAdminDashboard() {

        AdminDashboardDTO dto = new AdminDashboardDTO();

        // ---------- TOTAL ORDERS ----------
        long totalOrders = orderRepo.count();
        dto.setTotalOrders(totalOrders);

        // ---------- TOTAL REVENUE ----------
        double totalRevenue = orderRepo.findAll()
                .stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
        dto.setTotalRevenue(totalRevenue);

        // ---------- TOP RESTAURANT ----------
        Map<String, Long> restStats = new HashMap<>();

        for (Order o : orderRepo.findAll()) {
            o.getItems().forEach(item -> {
                String rname = item.getFood().getRestaurant().getName();
                restStats.put(rname, restStats.getOrDefault(rname, 0L) + 1);
            });
        }

        if (!restStats.isEmpty()) {
            String topRestaurant = Collections.max(restStats.entrySet(), Map.Entry.comparingByValue()).getKey();
            long topCount = restStats.get(topRestaurant);

            dto.setTopRestaurant(topRestaurant);
            dto.setTopRestaurantOrders(topCount);
        }

        return dto;
    }
}