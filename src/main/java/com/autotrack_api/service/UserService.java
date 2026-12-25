
package com.autotrack_api.service;

import java.util.List;

import com.autotrack_api.model.UserModel;



public interface UserService {

    // Register new user
    UserModel registerUser(UserModel user);

    // Get user by ID
    UserModel getUserById(Long id);

    // Get user by email
    UserModel getUserByEmail(String email);

    // Get all users
    List<UserModel> getAllUsers();

}
