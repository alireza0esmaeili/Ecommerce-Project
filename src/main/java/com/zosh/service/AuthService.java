package com.zosh.service;

import com.zosh.dto.AuthResponse;
import com.zosh.dto.LoginRequest;
import com.zosh.dto.RegisterRequest;
import com.zosh.entity.User;
import jakarta.mail.MessagingException;

public interface AuthService {

    void sendOtp(String email) throws MessagingException;

    AuthResponse signUpOrIn(RegisterRequest request) throws MessagingException;

    User signUp(RegisterRequest request);

    AuthResponse signIn(LoginRequest request);

    AuthResponse verifyOtp(String email, String otp);


}
