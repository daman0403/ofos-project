package com.example.ofos.controller;

import com.example.ofos.dto.AdminDashboardDTO;
import com.example.ofos.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/dashboard")
    public AdminDashboardDTO getDashboard() {
        return analyticsService.getAdminDashboard();
    }
}