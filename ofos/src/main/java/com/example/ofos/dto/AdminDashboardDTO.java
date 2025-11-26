package com.example.ofos.dto;

import lombok.Data;

@Data
public class AdminDashboardDTO {

    private long totalOrders;
    private double totalRevenue;
    private String topRestaurant;
    private long topRestaurantOrders;
}