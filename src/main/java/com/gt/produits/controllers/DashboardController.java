package com.gt.produits.controllers;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;
import java.util.HashMap;

@RestController
public class DashboardController {
    @GetMapping("/api/dashboard/stats")
    public Map<String, Object> getStats() {
        return new HashMap<>();
    }
}
