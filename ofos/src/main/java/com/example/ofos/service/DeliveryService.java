package com.example.ofos.service;

import com.example.ofos.entity.DeliveryAgent;
import com.example.ofos.entity.Order;
import com.example.ofos.entity.OrderStatus;
import com.example.ofos.repository.DeliveryAgentRepository;
import com.example.ofos.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryAgentRepository agentRepository;
    private final OrderRepository orderRepository;

    // Admin: create agent
    public DeliveryAgent addAgent(DeliveryAgent agent) {
        return agentRepository.save(agent);
    }

    // Admin: list agents
    public List<DeliveryAgent> getAllAgents() {
        return agentRepository.findAll();
    }

    // Admin: list available agents
    public List<DeliveryAgent> getAvailableAgents() {
        return agentRepository.findByAvailableTrue();
    }

    // Admin: assign an order to an agent
    public Order assignOrderToAgent(Long orderId, Long agentId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING && order.getStatus() != OrderStatus.ACCEPTED) {
            throw new RuntimeException("Only PENDING or ACCEPTED orders can be assigned");
        }

        DeliveryAgent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        if (!agent.isAvailable()) {
            throw new RuntimeException("Agent not available");
        }

        order.setDeliveryAgent(agent);
        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);
        agent.setAvailable(false);

        agentRepository.save(agent);
        return orderRepository.save(order);
    }

    // Delivery agent updates the status to DELIVERED (or OUT_FOR_DELIVERY if needed)
    public Order updateOrderStatusByAgent(Long orderId, OrderStatus status) {
        if (status != OrderStatus.OUT_FOR_DELIVERY && status != OrderStatus.DELIVERED) {
            throw new RuntimeException("Delivery agent can only set OUT_FOR_DELIVERY or DELIVERED");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        DeliveryAgent agent = order.getDeliveryAgent();
        if (agent == null) {
            throw new RuntimeException("No agent assigned to this order");
        }

        order.setStatus(status);

        if (status == OrderStatus.DELIVERED) {
            // free up the agent
            agent.setAvailable(true);
            agentRepository.save(agent);
        }

        return orderRepository.save(order);
    }

    // Agent: get orders assigned to a specific agent
    public List<Order> getOrdersForAgent(Long agentId) {
        DeliveryAgent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));
        return orderRepository.findAll().stream()
                .filter(o -> o.getDeliveryAgent() != null && o.getDeliveryAgent().getId().equals(agent.getId()))
                .toList();
    }
}