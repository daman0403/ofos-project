package com.example.ofos.service;

import com.example.ofos.entity.FoodItem;
import com.example.ofos.entity.Restaurant;
import com.example.ofos.repository.FoodItemRepository;
import com.example.ofos.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodItemService {

    private final FoodItemRepository foodRepo;
    private final RestaurantRepository restaurantRepo;

    public FoodItem addFood(Long restaurantId, FoodItem food) {
        Restaurant restaurant = restaurantRepo.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        food.setRestaurant(restaurant);
        return foodRepo.save(food);
    }

    public List<FoodItem> getFoodByRestaurant(Long restaurantId) {
        return foodRepo.findByRestaurantId(restaurantId);
    }
}