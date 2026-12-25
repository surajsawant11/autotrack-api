package com.autotrack_api.service.impl;

import com.autotrack_api.model.ExpenseModel;
import com.autotrack_api.repo.ExpenseRepo;
import com.autotrack_api.security.CurrentUserService;
import com.autotrack_api.service.DashboardService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final ExpenseRepo expenseRepository;
    private final CurrentUserService currentUserService;

    public DashboardServiceImpl(ExpenseRepo expenseRepository,CurrentUserService currentUserService) {
        this.expenseRepository = expenseRepository;
       this.currentUserService = currentUserService;
    }

    // Get all expenses belonging to a particular customer
    private List<ExpenseModel> getUserExpenses() {
       Long userId = currentUserService.getCurrentUserId();

        return expenseRepository.findAll()
                .stream()
                .filter(expense ->
                        expense.getVehicle() != null
                        && expense.getVehicle().getUser() != null
                        && expense.getVehicle().getUser().getId().equals(userId))
                .collect(Collectors.toList());
    }

    // 1. Total expenses
    @SuppressWarnings("null")
    @Override
    public BigDecimal getTotalExpenses() {

        return getUserExpenses()
                .stream()
                .map(expense -> expense.getAmount() == null
                        ? BigDecimal.ZERO : expense.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // 2. Current month's expenses
    @SuppressWarnings("null")
    @Override
    public BigDecimal getMonthlyExpenses() {

        YearMonth currentMonth = YearMonth.now();

        return getUserExpenses()
                .stream()
                .filter(expense -> expense.getExpenseDate() != null
                        && YearMonth.from(expense.getExpenseDate())
                        .equals(currentMonth))
                .map(expense -> expense.getAmount() == null
                        ? BigDecimal.ZERO : expense.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // 3. Category-wise expenses
    @SuppressWarnings("null")
    @Override
    public Map<String, BigDecimal> getCategoryWiseExpenses() {
        return getUserExpenses()
                .stream()
                .filter(expense -> expense.getCategory() != null)
                .collect(Collectors.groupingBy(
                        expense -> expense.getCategory().name(),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                expense -> expense.getAmount() == null
                                        ? BigDecimal.ZERO : expense.getAmount(),
                                BigDecimal::add
                        )
                ));
    }

    // 4. Vehicle-wise expenses
    @SuppressWarnings("null")
    // 4. Vehicle-wise expenses
    @Override
    public Map<String, BigDecimal> getVehicleWiseExpenses() {
        return getUserExpenses()
                .stream()
                .filter(expense -> expense.getVehicle() != null)
                .collect(Collectors.groupingBy(
                        expense -> expense.getVehicle().getVehicleName()
                                + " ("
                                + expense.getVehicle().getRegistrationNumber()
                                + ")",
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                expense -> expense.getAmount() == null
                                        ? BigDecimal.ZERO : expense.getAmount(),
                                BigDecimal::add
                        )
                ));
    }
}

