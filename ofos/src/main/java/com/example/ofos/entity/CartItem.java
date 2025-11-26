package com.example.ofos.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Food selected
    @ManyToOne
    private FoodItem food;

    // Quantity selected
    private int quantity;

    // This item belongs to a cart
    @ManyToOne
    @JsonBackReference
    private Cart cart;
}
