package com.autotrack_api.service.impl;



import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.autotrack_api.enums.Role;
import com.autotrack_api.model.UserModel;
import com.autotrack_api.repo.UserRepo;
import com.autotrack_api.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    // Register new user
    @Override
    public UserModel registerUser(UserModel user) {

        if (userRepo.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        // Default role for registration
        user.setRole(Role.CUSTOMER);

        user.setActive(true);

        return userRepo.save(user);
    }

    // Get user by ID
    @Override
    @Transactional(readOnly = true)
    public UserModel getUserById(Long id) {

        return userRepo.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with ID: " + id)
                );
    }

    // Get user by email
    @Override
    @Transactional(readOnly = true)
    public UserModel getUserByEmail(String email) {

        return userRepo.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("User not found!")
                );
    }

    // Get all users
    @Override
    @Transactional(readOnly = true)
    public List<UserModel> getAllUsers() {

        return userRepo.findAll();
    }
}

