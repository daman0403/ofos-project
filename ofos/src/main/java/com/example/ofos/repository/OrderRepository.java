package com.example.ofos.repository;

import com.example.ofos.entity.Order;
import com.example.ofos.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
