
package com.autotrack_api.controller;

import com.autotrack_api.dto.ApiResponse;
import com.autotrack_api.dto.UserRegistrationRequest;
import com.autotrack_api.dto.UserResponse;

import com.autotrack_api.model.UserModel;
import com.autotrack_api.security.CurrentUserService;
import com.autotrack_api.service.UserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
// @CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserService userService;
    private final CurrentUserService currentUserService;

    // Register customer
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> registerUser(
            @Valid @RequestBody UserRegistrationRequest request) {

        UserModel user = new UserModel();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        UserModel savedUser = userService.registerUser(user);

        UserResponse response = convertToResponse(savedUser);

        return new ResponseEntity<>(
                new ApiResponse<>(
                        true,
                        "User registered successfully",
                        response
                ),
                HttpStatus.CREATED
        );
    }

    // Get user by ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(
            @PathVariable Long id) {

        UserModel user = userService.getUserById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "User fetched successfully",
                        convertToResponse(user)
                )
        );
    }

    // Get all users
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {

        List<UserResponse> users = userService.getAllUsers()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Users fetched successfully",
                        users
                )
        );
    }

    // Convert entity to response DTO
    private UserResponse convertToResponse(UserModel user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole() != null ? user.getRole().name() : null,
                user.getActive()
        );
    }

    @GetMapping("/me")
@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
public ResponseEntity<UserResponse> getMyProfile() {

    UserModel user = currentUserService.getCurrentUser();

    UserResponse response = new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole().name(),
            user.getActive()
    );

    return ResponseEntity.ok(response);
}
}
