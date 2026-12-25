package com.autotrack_api.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.autotrack_api.enums.ExpenseCategory;
import com.autotrack_api.exception.ResourceNotFoundException;
import com.autotrack_api.model.ExpenseModel;
import com.autotrack_api.model.VehicleModel;
import com.autotrack_api.repo.ExpenseRepo;
import com.autotrack_api.repo.VehicleRepo;
import com.autotrack_api.security.CurrentUserService;
import com.autotrack_api.service.ExpenseService;

@Service
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepo expenseRepository;
    private final VehicleRepo vehicleRepository;
    private final CurrentUserService currentUserService;

    public ExpenseServiceImpl(
            ExpenseRepo expenseRepository,
            VehicleRepo vehicleRepository,
            CurrentUserService currentUserService) {

        this.expenseRepository = expenseRepository;
        this.vehicleRepository = vehicleRepository;
        this.currentUserService = currentUserService;
    }

    private ExpenseModel getAuthorizedExpense(Long expenseId) {

        ExpenseModel expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        Long currentUserId = currentUserService.getCurrentUserId();

        if (!expense.getVehicle().getUser().getId().equals(currentUserId)) {
            throw new ResourceNotFoundException("Expense not found");
        }

        return expense;
    }

    // Add expense
    @Override
    public ExpenseModel addExpense(ExpenseModel expense, Long vehicleId) {
        VehicleModel vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        if (!vehicle.getUser().getId()
                .equals(currentUserService.getCurrentUserId())) {
            throw new ResourceNotFoundException("Vehicle not found");
        }

        expense.setVehicle(vehicle);

        return expenseRepository.save(expense);
    }

    // Update expense
    @Override
    public ExpenseModel updateExpense(Long expenseId, ExpenseModel expense) {

        ExpenseModel existingExpense = getAuthorizedExpense(expenseId);

        validateAmount(expense.getAmount());

        existingExpense.setCategory(expense.getCategory());
        existingExpense.setAmount(expense.getAmount());
        existingExpense.setExpenseDate(expense.getExpenseDate());
        existingExpense.setDescription(expense.getDescription());
        existingExpense.setPaymentMode(expense.getPaymentMode());
        existingExpense.setBillNumber(expense.getBillNumber());

        return expenseRepository.save(existingExpense);
    }

    @Override
    @Transactional(readOnly = true)
    public ExpenseModel getExpenseById(Long expenseId) {
        return getAuthorizedExpense(expenseId);
    }

    // Get all expenses
   @Override
@Transactional(readOnly = true)
public List<ExpenseModel> getAllExpenses() {

    Long userId = currentUserService.getCurrentUserId();

    return expenseRepository.findAll().stream()
            .filter(expense ->
                    expense.getVehicle().getUser().getId().equals(userId))
            .collect(java.util.stream.Collectors.toList());
}

    // Get expenses by vehicle ID
    @Override
@Transactional(readOnly = true)
public List<ExpenseModel> getExpensesByVehicleId(Long vehicleId) {

    VehicleModel vehicle = vehicleRepository.findById(vehicleId)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Vehicle not found"));

    if (!vehicle.getUser().getId()
            .equals(currentUserService.getCurrentUserId())) {
        throw new ResourceNotFoundException("Vehicle not found");
    }

    return expenseRepository.findByVehicleId(vehicleId);
}

    // Get expenses by category
    @Override
@Transactional(readOnly = true)
public List<ExpenseModel> getExpensesByCategory(ExpenseCategory category) {

    Long userId = currentUserService.getCurrentUserId();

    return expenseRepository.findByCategory(category).stream()
            .filter(expense ->
                    expense.getVehicle().getUser().getId().equals(userId))
            .collect(java.util.stream.Collectors.toList());
}

    // Delete expense
    @Override
    public void deleteExpense(Long expenseId) {
        ExpenseModel expense = getAuthorizedExpense(expenseId);
        expenseRepository.delete(expense);
    }

    // Validate expense amount
    private void validateAmount(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException(
                    "Expense amount must be greater than zero!");
        }
    }
}
