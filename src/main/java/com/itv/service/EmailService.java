package com.itv.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendResetEmail(String toEmail, String resetLink) {
    	
    	 System.out.println("Sending email to: " + toEmail);
    	 System.out.println("Reset link: " + resetLink);
    	    
        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("poojasulgekar20@gmail.com"); // same as spring.mail.username
        message.setTo(toEmail);
        message.setSubject("Reset Password - Invoice Management System");
        message.setText(
                "Click the link below to reset your password:\n\n"
                + resetLink
                + "\n\nThis link is valid for 15 minutes."
        );

        mailSender.send(message);
        
        System.out.println("Email sent successfully");
    }
    
    public void sendVerificationEmail(String toEmail, String verifyLink) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Verify Your Email");

        message.setText(
                "Click below link to verify your account:\n\n"
                + verifyLink
        );

        mailSender.send(message);
    }
}