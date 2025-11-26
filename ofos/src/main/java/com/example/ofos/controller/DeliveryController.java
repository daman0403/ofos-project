package com.example.ofos.controller;

import com.example.ofos.entity.DeliveryAgent;
import com.example.ofos.entity.Order;
import com.example.ofos.entity.OrderStatus;
import com.example.ofos.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    // Admin endpoints (keep simple role-check in controller)
    @PostMapping("/agent")
    public DeliveryAgent addAgent(@RequestBody DeliveryAgent agent, Authentication auth) {
        // simple role check
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equalsIgnoreCase("ADMIN"));
        if (!isAdmin) throw new RuntimeException("Only admin can add agents");
        return deliveryService.addAgent(agent);
    }

    @GetMapping("/agents")
    public List<DeliveryAgent> listAgents(Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equalsIgnoreCase("ADMIN"));
        if (!isAdmin) throw new RuntimeException("Only admin can view agents");
        return deliveryService.getAllAgents();
    }

    @GetMapping("/agents/available")
    public List<DeliveryAgent> availableAgents(Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equalsIgnoreCase("ADMIN"));
        if (!isAdmin) throw new RuntimeException("Only admin can view agents");
        return deliveryService.getAvailableAgents();
    }

    // Admin: assign order to agent
    @PostMapping("/assign")
    public Order assignOrder(@RequestParam Long orderId,
                             @RequestParam Long agentId,
                             Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equalsIgnoreCase("ADMIN"));
        if (!isAdmin) throw new RuntimeException("Only admin can assign orders");
        return deliveryService.assignOrderToAgent(orderId, agentId);
    }

    // Delivery agent: get their assigned orders (agentId required)
    @GetMapping("/agent/{agentId}/orders")
    public List<Order> getAssignedOrders(@PathVariable Long agentId, Authentication auth) {
        // allow admin or agent (we keep check simple)
        boolean isAgentOrAdmin = auth.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equalsIgnoreCase("DELIVERY_AGENT") ||
                               g.getAuthority().equalsIgnoreCase("ADMIN"));
        if (!isAgentOrAdmin) throw new RuntimeException("Access denied");
        return deliveryService.getOrdersForAgent(agentId);
    }

    // Delivery agent updates status
    @PutMapping("/update-status")
    public Order updateStatus(@RequestParam Long orderId,
                              @RequestParam OrderStatus status,
                              Authentication auth) {
        boolean isAgent = auth.getAuthorities().stream()
                .anyMatch(g -> g.getAuthority().equalsIgnoreCase("DELIVERY_AGENT"));
        if (!isAgent) throw new RuntimeException("Only delivery agents can update status");
        return deliveryService.updateOrderStatusByAgent(orderId, status);
    }
}