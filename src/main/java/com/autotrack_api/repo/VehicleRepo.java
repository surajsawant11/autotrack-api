
package com.autotrack_api.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autotrack_api.model.VehicleModel;


@Repository
public interface VehicleRepo extends JpaRepository<VehicleModel, Long> {

    // Get all vehicles belonging to a customer
    List<VehicleModel> findByUserId(Long userId);

    // Check duplicate vehicle registration number
    boolean existsByRegistrationNumber(String registrationNumber);

}
