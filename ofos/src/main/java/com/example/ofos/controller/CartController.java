package com.example.ofos.controller;

import com.example.ofos.entity.Cart;
import com.example.ofos.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Cart addToCart(
            Authentication auth,
            @RequestParam Long foodId,
            @RequestParam int quantity) {

        return cartService.addToCart(auth.getName(), foodId, quantity);
    }

    @GetMapping
    public Cart getCart(Authentication auth) {
        return cartService.getUserCart(auth.getName());
    }

    @PutMapping("/update/{itemId}")
    public Cart updateQty(@PathVariable Long itemId, @RequestParam int quantity) {
        return cartService.updateQuantity(itemId, quantity);
    }

    @DeleteMapping("/remove/{itemId}")
    public Cart removeItem(@PathVariable Long itemId) {
        return cartService.removeItem(itemId);
    }

    @DeleteMapping("/clear")
    public String clearCart(Authentication auth) {
        cartService.clearCart(auth.getName());
        return "Cart cleared";
    }
}