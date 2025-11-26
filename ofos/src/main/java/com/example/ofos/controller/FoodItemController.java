package com.example.ofos.controller;

import com.example.ofos.entity.FoodItem;
import com.example.ofos.service.FoodItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
@RequiredArgsConstructor
public class FoodItemController {

    private final FoodItemService foodService;

    @PostMapping("/add/{restaurantId}")
    public FoodItem addFood(
            @PathVariable Long restaurantId,
            @RequestBody FoodItem food) {
        return foodService.addFood(restaurantId, food);
    }

    @GetMapping("/{restaurantId}")
    public List<FoodItem> getFood(@PathVariable Long restaurantId) {
        return foodService.getFoodByRestaurant(restaurantId);
    }
}