package com.example.ofos.service;

import com.example.ofos.entity.*;
import com.example.ofos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    // -----------------------------------------
    // PLACE ORDER
    // -----------------------------------------
    public Order placeOrder(String email) {

        // Step 1: load user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Step 2: load user's cart
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found for user!"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty!");
        }

        // Step 3: create order
        Order order = new Order();
        order.setUser(user);

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        // Convert CartItems → OrderItems
        for (CartItem ci : cart.getItems()) {

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setFood(ci.getFood());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getFood().getPrice() * ci.getQuantity());

            total += oi.getPrice();

            orderItems.add(oi);
        }

        order.setItems(orderItems);
        order.setTotalAmount(total);
        order.setStatus(OrderStatus.PENDING);

        // Step 4: Save order to DB
        Order savedOrder = orderRepository.save(order);

        // Step 5: clear cart after placing order
        cartItemRepository.deleteAll(cart.getItems());
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }

    // -----------------------------------------
    // GET USER ORDERS
    // -----------------------------------------
    public List<Order> getUserOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByUser(user);
    }

    // -----------------------------------------
    // ADMIN: GET ALL ORDERS
    // -----------------------------------------
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // -----------------------------------------
    // UPDATE ORDER STATUS
    // -----------------------------------------
    public Order updateStatus(Long id, OrderStatus status) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);

        return orderRepository.save(order);
    }
}