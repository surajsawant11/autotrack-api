package com.autotrack_api.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.autotrack_api.enums.ExpenseCategory;
import com.autotrack_api.model.ExpenseModel;

@Repository
public interface ExpenseRepo extends JpaRepository<ExpenseModel, Long> {

    // Get expenses by vehicle ID
    List<ExpenseModel> findByVehicleId(Long vehicleId);

    // Get expenses by category
    List<ExpenseModel> findByCategory(ExpenseCategory category);

    // Get expenses by vehicle and category
    List<ExpenseModel> findByVehicleIdAndCategory(
            Long vehicleId,
            ExpenseCategory category
    );

}

