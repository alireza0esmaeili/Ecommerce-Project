package com.zosh.controller;


import com.zosh.dto.AuthResponse;
import com.zosh.dto.LoginRequest;
import com.zosh.dto.RegisterRequest;
import com.zosh.dto.Response;
import com.zosh.entity.User;
import com.zosh.entity.VerificationCode;
import com.zosh.service.AuthService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private AuthService authService;


    @PostMapping("/otp/send")
    public ResponseEntity<Response> sendOtp(@RequestBody VerificationCode request) throws MessagingException {

        authService.sendOtp(request.getEmail());
        Response response = new Response();
        response.setStatus(200);
        response.setMessage("otp sent successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signuporin")
    public ResponseEntity<AuthResponse> SignUpOrIn(@RequestBody RegisterRequest request) throws MessagingException {

        AuthResponse response = authService.signUpOrIn(request);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/signup")
    public ResponseEntity<User> SignUp(@RequestBody RegisterRequest request) throws MessagingException {

        User user = authService.signUp(request);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/otp/verify")
    public ResponseEntity<AuthResponse> verifyOtp(@RequestParam String email, @RequestParam String otp) throws MessagingException {

        AuthResponse response = authService.verifyOtp(email, otp);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/signin")
    public ResponseEntity<AuthResponse> signIn(@RequestBody LoginRequest request) throws MessagingException {

        AuthResponse response = authService.signIn(request);
        return ResponseEntity.ok(response);
    }

}
