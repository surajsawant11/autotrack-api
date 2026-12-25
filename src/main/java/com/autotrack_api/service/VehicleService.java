
package com.autotrack_api.service;

import java.util.List;

import com.autotrack_api.model.VehicleModel;

public interface VehicleService {

    // Add new vehicle
    VehicleModel addVehicle(VehicleModel vehicle, Long userId);

    // Update existing vehicle
    VehicleModel updateVehicle(Long vehicleId, VehicleModel vehicle);

    // Get vehicle by ID
    VehicleModel getVehicleById(Long vehicleId);

    // Get all vehicles
    List<VehicleModel> getAllVehicles();

    // Get vehicles by customer ID
    List<VehicleModel> getVehiclesByUserId(Long userId);

    // Delete vehicle
    void deleteVehicle(Long vehicleId);

}
