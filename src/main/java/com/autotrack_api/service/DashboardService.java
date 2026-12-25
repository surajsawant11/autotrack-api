package com.autotrack_api.service;

import java.math.BigDecimal;
import java.util.Map;

public interface DashboardService {

    // Calculate total expenses
    BigDecimal getTotalExpenses();

    // Calculate current month expenses
    BigDecimal getMonthlyExpenses();

    // Calculate category-wise expenses
    Map<String, BigDecimal> getCategoryWiseExpenses( );

    // Calculate vehicle-wise expenses
    Map<String, BigDecimal> getVehicleWiseExpenses();

}

