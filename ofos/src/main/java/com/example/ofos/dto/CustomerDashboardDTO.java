package com.example.ofos.dto;

import lombok.Data;
import java.util.List;

@Data
public class CustomerDashboardDTO {
    private long totalOrders;
    private double totalSpending;
    private long activeOrders;
    private List<String> recentItems;
    private String favoriteRestaurant;
}