package com.example.ofos.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class DeliveryAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String phone;

    private String vehicle;

    private boolean available = true;

    // Linking DeliveryAgent to User
    @OneToOne
    private User user;

    // Linking assigned orders
    @JsonIgnore
    @OneToMany(mappedBy = "deliveryAgent")
    private List<Order> orders;
}