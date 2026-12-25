
package com.autotrack_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.autotrack_api.enums.ExpenseCategory;
import com.autotrack_api.model.ExpenseModel;
import com.autotrack_api.service.ExpenseService;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "http://localhost:4200")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Add expense
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/vehicle/{vehicleId}")
    public ResponseEntity<ExpenseModel> addExpense(
            @PathVariable Long vehicleId,
            @RequestBody ExpenseModel expense) {

        ExpenseModel savedExpense =
                expenseService.addExpense(expense, vehicleId);

        return new ResponseEntity<>(
                savedExpense,
                HttpStatus.CREATED
        );
    }

    // Update expense
    @PutMapping("/{expenseId}")
    public ResponseEntity<ExpenseModel> updateExpense(
            @PathVariable Long expenseId,
            @RequestBody ExpenseModel expense) {

        return ResponseEntity.ok(
                expenseService.updateExpense(expenseId, expense)
        );
    }

    // Get expense by ID
    @GetMapping("/{expenseId}")
    public ResponseEntity<ExpenseModel> getExpenseById(
            @PathVariable Long expenseId) {

        return ResponseEntity.ok(
                expenseService.getExpenseById(expenseId)
        );
    }

    // Get all expenses
    @GetMapping
    public ResponseEntity<List<ExpenseModel>> getAllExpenses() {

        return ResponseEntity.ok(
                expenseService.getAllExpenses()
        );
    }

    // Get expenses by vehicle ID
    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<ExpenseModel>> getExpensesByVehicleId(
            @PathVariable Long vehicleId) {

        return ResponseEntity.ok(
                expenseService.getExpensesByVehicleId(vehicleId)
        );
    }

    // Get expenses by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ExpenseModel>> getExpensesByCategory(
            @PathVariable ExpenseCategory category) {

        return ResponseEntity.ok(
                expenseService.getExpensesByCategory(category)
        );
    }

    // Delete expense
    @DeleteMapping("/{expenseId}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable Long expenseId) {

        expenseService.deleteExpense(expenseId);

        return ResponseEntity.ok(
                "Expense deleted successfully!"
        );
    }
}
