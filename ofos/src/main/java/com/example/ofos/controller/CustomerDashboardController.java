package com.example.ofos.controller;

import com.example.ofos.dto.CustomerDashboardDTO;
import com.example.ofos.security.JwtUtil;
import com.example.ofos.service.CustomerDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer/dashboard")
@RequiredArgsConstructor
public class CustomerDashboardController {

    private final CustomerDashboardService dashboardService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public CustomerDashboardDTO getDashboard(@RequestHeader("Authorization") String authHeader) {
        String email = jwtUtil.extractEmail(authHeader.substring(7));
        return dashboardService.getDashboard(email);
    }
}