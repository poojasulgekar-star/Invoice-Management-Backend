package com.itv.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itv.entity.User;
import com.itv.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EmailService emailService;

    @Override
    public User register(User user) {

        Optional<User> existingUser =
                userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // Email Verification Token
        String token = UUID.randomUUID().toString();

        user.setStatus("active");

        user.setVerified(false);

        user.setVerificationToken(token);

        User savedUser = userRepository.save(user);

        String verifyLink =
                "http://localhost:8080/auth/verify-email/" + token;

        emailService.sendVerificationEmail(
                savedUser.getEmail(),
                verifyLink
        );

        return savedUser;
    }

    @Override
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if (!user.getPasswordHash().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.getStatus().equalsIgnoreCase("active")) {
            throw new RuntimeException("User is inactive");
        }
        
        if (!user.getVerified()) {
            throw new RuntimeException(
                    "Please verify your email first"
            );
        }

        return user;
    }
    @Override
    public long countUsers() {
        return userRepository.count();
    }
    
    @Override
    public String forgotPassword(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));

        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        user.setResetTokenExpiry(LocalDateTime.now().plusMinutes(15));

        userRepository.save(user);

        String resetLink = "http://localhost:5173/reset-password/" + token;

        emailService.sendResetEmail(user.getEmail(), resetLink);

        return "Reset password link sent to your email";
    }

    @Override
    public String resetPassword(String token, String newPassword) {

        User user = userRepository.findByResetToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Reset token expired");
        }

        user.setPasswordHash(newPassword);
        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        userRepository.save(user);

        return "Password reset successfully";
    }
    
    @Override
    public String verifyEmail(String token) {

        User user = userRepository
                .findByVerificationToken(token)
                .orElseThrow(() ->
                        new RuntimeException("Invalid token"));

        user.setVerified(true);
        user.setVerificationToken(null);

        userRepository.save(user);

        return "Email verified successfully";
    }
}