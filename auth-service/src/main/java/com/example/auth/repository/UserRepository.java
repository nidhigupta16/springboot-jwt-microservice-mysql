package com.example.auth.repository;

import com.example.auth.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // User findByUsername(String username);
    Optional<User> findByUsername(String username);
}
