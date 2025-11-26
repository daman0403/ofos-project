package com.example.ofos.controller;

import com.example.ofos.dto.DeliveryDashboardDTO;
import com.example.ofos.security.JwtUtil;
import com.example.ofos.service.DeliveryDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/delivery/dashboard")
@RequiredArgsConstructor
public class DeliveryDashboardController {

    private final DeliveryDashboardService dashboardService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public DeliveryDashboardDTO getDashboard(@RequestHeader("Authorization") String authHeader) {
        String email = jwtUtil.extractEmail(authHeader.substring(7));
        return dashboardService.getDashboard(email);
    }
}
