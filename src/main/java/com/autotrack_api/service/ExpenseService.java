package com.autotrack_api.service;

import java.util.List;


import com.autotrack_api.enums.ExpenseCategory;
import com.autotrack_api.model.ExpenseModel;

public interface ExpenseService {

    // Add new expense
    ExpenseModel addExpense(ExpenseModel expense, Long vehicleId);

    // Update expense
    ExpenseModel updateExpense(Long expenseId, ExpenseModel expense);

    // Get expense by ID
    ExpenseModel getExpenseById(Long expenseId);

    // Get all expenses
    List<ExpenseModel> getAllExpenses();

    // Get expenses by vehicle ID
    List<ExpenseModel> getExpensesByVehicleId(Long vehicleId);

    // Get expenses by category
    List<ExpenseModel> getExpensesByCategory(
            ExpenseCategory category);

    // Delete expense
    void deleteExpense(Long expenseId);

}

