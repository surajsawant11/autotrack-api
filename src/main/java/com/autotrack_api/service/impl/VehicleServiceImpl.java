package com.autotrack_api.service.impl;




import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.autotrack_api.exception.ResourceNotFoundException;
import com.autotrack_api.model.UserModel;
import com.autotrack_api.model.VehicleModel;
import com.autotrack_api.repo.UserRepo;
import com.autotrack_api.repo.VehicleRepo;
import com.autotrack_api.security.CurrentUserService;
import com.autotrack_api.service.VehicleService;

@Service
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepo vehicleRepository;
    private final UserRepo userRepository;
    private final CurrentUserService currentUserService;

    public VehicleServiceImpl(
            VehicleRepo vehicleRepository,
            UserRepo userRepository,CurrentUserService currentUserService) {

        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
    }

    // Add vehicle
    @Override
    public VehicleModel addVehicle(VehicleModel vehicle, Long userId) {

        // UserModel user = userRepository.findById(userId)
        //         .orElseThrow(() ->
        //             new RuntimeException("User not found!")
        //         );

        UserModel user = currentUserService.getCurrentUser();

        if (vehicleRepository.existsByRegistrationNumber(
                vehicle.getRegistrationNumber())) {
            throw new RuntimeException(
                    "Vehicle registration number already exists!"
            );
        }

        vehicle.setId(null);
        
        vehicle.setUser(user);

        return vehicleRepository.save(vehicle);
    }

    // Update vehicle
    @Override
    public VehicleModel updateVehicle(Long vehicleId, VehicleModel vehicle) {

        VehicleModel existingVehicle = getVehicleById(vehicleId);

        if (!existingVehicle.getRegistrationNumber()
                .equalsIgnoreCase(vehicle.getRegistrationNumber())
                && vehicleRepository.existsByRegistrationNumber(
                        vehicle.getRegistrationNumber())) {

            throw new RuntimeException(
                    "Registration number already exists!"
            );
        }

        existingVehicle.setVehicleName(vehicle.getVehicleName());
        existingVehicle.setRegistrationNumber(
                vehicle.getRegistrationNumber());
        existingVehicle.setVehicleType(vehicle.getVehicleType());
        existingVehicle.setBrand(vehicle.getBrand());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setManufacturingYear(
                vehicle.getManufacturingYear());

        return vehicleRepository.save(existingVehicle);
    }

    // Get vehicle by ID
    @Override
    @Transactional(readOnly = true)
    public VehicleModel getVehicleById(Long vehicleId) {

        VehicleModel vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle not found"));

        Long currentUserId = currentUserService.getCurrentUserId();

        if (!vehicle.getUser().getId().equals(currentUserId)) {
            throw new ResourceNotFoundException("Vehicle not found");
        }

        return vehicle;
    }

    // Get all vehicles
    @Override
    @Transactional(readOnly = true)
    public List<VehicleModel> getAllVehicles() {

       return vehicleRepository.findByUserId(
        currentUserService.getCurrentUserId());
    }

    // Get vehicles by customer ID
    @Override
    @Transactional(readOnly = true)
    public List<VehicleModel> getVehiclesByUserId(Long userId) {

       return vehicleRepository.findByUserId(
        currentUserService.getCurrentUserId());
    }

    // Delete vehicle
    @Override
    public void deleteVehicle(Long vehicleId) {

        VehicleModel vehicle = getVehicleById(vehicleId);

        vehicleRepository.delete(vehicle);
    }
}

