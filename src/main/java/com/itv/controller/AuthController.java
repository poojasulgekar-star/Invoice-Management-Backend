package com.itv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.itv.entity.User;
import com.itv.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return userService.login(
                user.getEmail(),
                user.getPasswordHash()
        );
    }
    
    @GetMapping("/users/count")
    public long countUsers() {
        return userService.countUsers();
    }
    
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody User user) {
        return userService.forgotPassword(user.getEmail());
    }

    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody User user) {
        return userService.resetPassword(
                user.getResetToken(),
                user.getPasswordHash()
        );
    }
    
    @GetMapping("/verify-email/{token}")
    public String verifyEmail(
            @PathVariable String token) {

        return userService.verifyEmail(token);
    }
}