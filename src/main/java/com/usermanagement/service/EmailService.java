package com.usermanagement.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendPasswordResetEmail(String toEmail, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Password Reset Request");
        message.setText("To reset your password, use this token: \n\n" + token
                + "\n\nThis token expires in 20 minutes."
                + "\n\nIf you did not request a password reset, ignore this email.");
        mailSender.send(message);
    }

    //  New verification email
    public void sendVerificationEmail(String toEmail, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Verify Your Email Address");
        message.setText("Thank you for registering!"
                + "\n\nPlease verify your email using this token: \n\n" + token
                + "\n\nOr click this link: "
                + "http://localhost:8082/api/auth/verify-email?token=" + token
                + "\n\nIf you did not register, ignore this email.");
        mailSender.send(message);
    }
}