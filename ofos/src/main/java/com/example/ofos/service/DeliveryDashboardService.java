package com.example.ofos.service;

import com.example.ofos.dto.DeliveryDashboardDTO;
import com.example.ofos.entity.DeliveryAgent;
import com.example.ofos.entity.Order;
import com.example.ofos.repository.DeliveryAgentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeliveryDashboardService {

    private final DeliveryAgentRepository agentRepo;

    public DeliveryDashboardDTO getDashboard(String email) {

        DeliveryAgent agent = agentRepo.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        List<Order> orders = agent.getOrders();

        DeliveryDashboardDTO dto = new DeliveryDashboardDTO();

        dto.setAssignedOrders(orders.size());
        dto.setCompletedOrders(
                orders.stream().filter(o -> o.getStatus().name().equals("DELIVERED")).count()
        );
        dto.setPendingOrders(
                orders.stream().filter(o -> !o.getStatus().name().equals("DELIVERED")).count()
        );

        dto.setEarnings(dto.getCompletedOrders() * 50);

        dto.setLastDeliveries(
                orders.stream()
                        .filter(o -> o.getStatus().name().equals("DELIVERED"))
                        .sorted(Comparator.comparing(Order::getId).reversed())
                        .limit(5)
                        .map(Order::getId)
                        .collect(Collectors.toList())
        );

        return dto;
    }
}