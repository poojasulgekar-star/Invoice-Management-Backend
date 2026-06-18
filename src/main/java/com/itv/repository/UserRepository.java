package com.itv.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itv.entity.User;

public interface UserRepository
        extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
    
    Optional<User> findByResetToken(String resetToken);
    
    Optional<User> findByVerificationToken(String verificationToken);
}