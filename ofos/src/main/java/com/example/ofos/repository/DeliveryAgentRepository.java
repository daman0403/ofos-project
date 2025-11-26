package com.example.ofos.repository;

import com.example.ofos.entity.DeliveryAgent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DeliveryAgentRepository extends JpaRepository<DeliveryAgent, Long> {

    List<DeliveryAgent> findByAvailableTrue();

    Optional<DeliveryAgent> findByUserEmail(String email);  // NEW
}