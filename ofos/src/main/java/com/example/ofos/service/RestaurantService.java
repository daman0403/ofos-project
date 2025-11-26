package com.example.ofos.service;

import com.example.ofos.entity.Restaurant;
import com.example.ofos.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public Restaurant add(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAll() {
        return restaurantRepository.findAll();
    }

    public Restaurant getById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public Restaurant update(Long id, Restaurant restaurant) {
        Restaurant existing = getById(id);

        existing.setName(restaurant.getName());
        existing.setAddress(restaurant.getAddress());
        existing.setCuisine(restaurant.getCuisine());
        existing.setImage(restaurant.getImage());

        return restaurantRepository.save(existing);
    }

    public void delete(Long id) {
        restaurantRepository.deleteById(id);
    }
}