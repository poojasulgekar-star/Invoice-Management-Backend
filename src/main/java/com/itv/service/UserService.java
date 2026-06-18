package com.itv.service;

import com.itv.entity.User;

public interface UserService {

    User register(User user);

    User login(String email, String password);
    
    long countUsers();
    
    String forgotPassword(String email);

    String resetPassword(String token, String newPassword);
    
    String verifyEmail(String token);

}