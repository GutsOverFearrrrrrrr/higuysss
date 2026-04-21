package com.FraudSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.FraudSystem.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}