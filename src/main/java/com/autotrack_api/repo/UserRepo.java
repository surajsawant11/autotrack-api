
package com.autotrack_api.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.autotrack_api.model.UserModel;

// import com.autotrack_api.entity.User;

@Repository
public interface UserRepo extends JpaRepository<UserModel, Long> {

    // Find user using email
    Optional<UserModel> findByEmail(String email);

    // Check whether email already exists
    boolean existsByEmail(String email);

}
