package com.example.ofos.dto;

import lombok.Data;
import java.util.List;

@Data
public class DeliveryDashboardDTO {

    private long assignedOrders;
    private long completedOrders;
    private long pendingOrders;
    private double earnings;
    private List<Long> lastDeliveries;
}