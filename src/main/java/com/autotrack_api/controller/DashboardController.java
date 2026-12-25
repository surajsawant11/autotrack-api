
package com.autotrack_api.controller;

import com.autotrack_api.service.DashboardService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // 1. Total expenses
    @GetMapping("/total/{userId}")
    public BigDecimal getTotalExpenses(@PathVariable Long userId) {
        return dashboardService.getTotalExpenses();
    }

    // 2. Current month's expenses
    @GetMapping("/monthly/{userId}")
    public BigDecimal getMonthlyExpenses(@PathVariable Long userId) {
        return dashboardService.getMonthlyExpenses();
    }

    // 3. Category-wise expenses
    @GetMapping("/category-wise/{userId}")
    public Map<String, BigDecimal> getCategoryWiseExpenses(
            @PathVariable Long userId) {
        return dashboardService.getCategoryWiseExpenses();
    }

    // 4. Vehicle-wise expenses
    @GetMapping("/vehicle-wise/{userId}")
    public Map<String, BigDecimal> getVehicleWiseExpenses(
            @PathVariable Long userId) {
        return dashboardService.getVehicleWiseExpenses();
    }
}
