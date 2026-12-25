package com.autotrack_api.controller;




import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.autotrack_api.model.VehicleModel;
import com.autotrack_api.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Add vehicle
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/user/{userId}")
    public ResponseEntity<VehicleModel> addVehicle(
            @PathVariable Long userId,
            @RequestBody VehicleModel vehicle) {

        VehicleModel savedVehicle =
                vehicleService.addVehicle(vehicle, userId);

        return new ResponseEntity<>(
                savedVehicle,
                HttpStatus.CREATED
        );
    }

    // Update vehicle
    @PutMapping("/{vehicleId}")
    public ResponseEntity<VehicleModel> updateVehicle(
            @PathVariable Long vehicleId,
            @RequestBody VehicleModel vehicle) {

        return ResponseEntity.ok(
                vehicleService.updateVehicle(vehicleId, vehicle)
        );
    }

    // Get vehicle by ID
    @GetMapping("/{vehicleId}")
    public ResponseEntity<VehicleModel> getVehicleById(
            @PathVariable Long vehicleId) {

        return ResponseEntity.ok(
                vehicleService.getVehicleById(vehicleId)
        );
    }

    // Get all vehicles
    @GetMapping
    public ResponseEntity<List<VehicleModel>> getAllVehicles() {

        return ResponseEntity.ok(
                vehicleService.getAllVehicles()
        );
    }

    // Get vehicles by customer ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<VehicleModel>> getVehiclesByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                vehicleService.getVehiclesByUserId(userId)
        );
    }

    // Delete vehicle
    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<String> deleteVehicle(
            @PathVariable Long vehicleId) {

        vehicleService.deleteVehicle(vehicleId);

        return ResponseEntity.ok(
                "Vehicle deleted successfully!"
        );
    }
}

