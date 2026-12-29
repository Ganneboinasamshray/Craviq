package com.craviq.restaurant.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    // Our first REST API endpoint
    @GetMapping("/api/health")
    public String healthCheck() {
        return "CravIQ Backend is running successfully!";
    }
}