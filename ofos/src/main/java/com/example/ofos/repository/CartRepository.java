package com.example.ofos.repository;

import com.example.ofos.entity.Cart;
import com.example.ofos.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}