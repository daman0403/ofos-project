package com.example.ofos.service;

import com.example.ofos.entity.*;
import com.example.ofos.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepo;
    private final CartItemRepository cartItemRepo;
    private final UserRepository userRepo;
    private final FoodItemRepository foodRepo;

    // Get cart for logged-in user
    public Cart getUserCart(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepo.findByUser(user)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setUser(user);
                    cart.setItems(new ArrayList<>());
                    return cartRepo.save(cart);
                });
    }

    // Add food to cart
    public Cart addToCart(String email, Long foodId, int quantity) {
        Cart cart = getUserCart(email);
        FoodItem food = foodRepo.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        // Check if item already exists
        CartItem existing = cart.getItems()
                .stream()
                .filter(item -> item.getFood().getId().equals(foodId))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
            cartItemRepo.save(existing);
        } else {
            CartItem item = new CartItem();
            item.setFood(food);
            item.setQuantity(quantity);
            item.setCart(cart);
            cart.getItems().add(item);
        }

        return cartRepo.save(cart);
    }

    public Cart updateQuantity(Long itemId, int qty) {
        CartItem item = cartItemRepo.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setQuantity(qty);
        cartItemRepo.save(item);

        return item.getCart();
    }

    public Cart removeItem(Long itemId) {
        CartItem item = cartItemRepo.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        Cart cart = item.getCart();
        cart.getItems().remove(item);
        cartItemRepo.delete(item);

        return cart;
    }

    public void clearCart(String email) {
        Cart cart = getUserCart(email);
        cart.getItems().clear();
        cartRepo.save(cart);
    }
}