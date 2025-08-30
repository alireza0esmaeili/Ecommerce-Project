package com.zosh.service.impl;

import com.zosh.dto.AuthResponse;
import com.zosh.dto.LoginRequest;
import com.zosh.dto.RegisterRequest;
import com.zosh.entity.Cart;
import com.zosh.entity.User;
import com.zosh.entity.VerificationCode;
import com.zosh.exceptions.AlreadyExistException;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.CartRepository;
import com.zosh.repository.UserRepository;
import com.zosh.repository.VerificationCodeRepository;
import com.zosh.security.CustomUserDetailsService;
import com.zosh.security.JwtUtils;
import com.zosh.service.AuthService;
import com.zosh.service.EmailService;
import com.zosh.utils.OtpUtil;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private VerificationCodeRepository verificationCodeRepository;

    @Autowired
    private EmailService emailService;


    @Override
    public void sendOtp(String email) throws MessagingException {

        User user = userRepository.findByEmail(email);
        if (user == null) throw new NotFoundException("user not found with provided email : " + email);

        VerificationCode isExist = verificationCodeRepository.findByEmail(email);
        if (isExist != null) verificationCodeRepository.delete(isExist);

        String otp = OtpUtil.generateOtp();

        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(otp);
        verificationCode.setEmail(email);
        verificationCodeRepository.save(verificationCode);

        String subject = "zosh bazzar login/signup otp";
        String text = "your login/sign otp is - " + otp;

        emailService.sendVerificationOtpEmail(email, otp, subject, text);

    }

    @Override
    public AuthResponse signUpOrIn(RegisterRequest request) throws MessagingException {



        AuthResponse response = new AuthResponse();
        User existUser = userRepository.findByEmail(request.getEmail());
        if (existUser != null){

            VerificationCode verificationCode = verificationCodeRepository.findByEmail(request.getEmail());

            if (verificationCode == null || !verificationCode.getOtp().equals(request.getOtp())){
                throw new InvalidCredentialsException("wrong otp...");
            }

            Authentication authentication = new UsernamePasswordAuthenticationToken(existUser, request.getPassword());
            SecurityContextHolder.getContext().setAuthentication(authentication);

            UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.getEmail());

            if (!passwordEncoder.matches(request.getPassword(), userDetails.getPassword())){
                throw new InvalidCredentialsException("password not match");
            }

            response.setJwt(jwtUtils.generateToken(userDetails));
            response.setMessage("user logged in successfully");
            response.setRole(existUser.getRole().name());
            return response;
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setMobile(request.getMobile());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);


        Authentication authentication = new UsernamePasswordAuthenticationToken(savedUser, request.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.getEmail());

        Cart cart = new Cart();
        cart.setUser(savedUser);
        cartRepository.save(cart);

        response.setJwt(jwtUtils.generateToken(userDetails));
        response.setMessage("user signned up successfully");
        response.setRole(savedUser.getRole().name());
        return response;
    }

    @Override
    public User signUp(RegisterRequest request) {


        if (userRepository.existsUserByEmail(request.getEmail())) throw new AlreadyExistException("user already exist with email : " + request.getEmail());


        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setMobile(request.getMobile());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        return savedUser;
    }

    @Override
    public AuthResponse signIn(LoginRequest request) {

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.getEmail());
        Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        AuthResponse response = new AuthResponse();
        response.setMessage("user logged in successfully");
        response.setJwt(jwtUtils.generateToken(userDetails));

        return response;
    }

    @Override
    public AuthResponse verifyOtp(String email, String otp) {

        User user = userRepository.findByEmail(email);
        if (user == null) throw new NotFoundException("user not found with email : " + email);

        VerificationCode verificationCode = verificationCodeRepository.findByEmail(email);

        if (verificationCode == null || !verificationCode.getOtp().equals(otp)){

            // بررسی انقضا: اگر زمان فعلی بیشتر از createdAt + 3 دقیقه باشه، منقضی شده
            Instant now = Instant.now();
            Instant expiryTime = verificationCode.getCreatedAt()
                    .plusMinutes(3)
                    .atZone(ZoneId.systemDefault())
                    .toInstant();

            if (now.isAfter(expiryTime)) {
                verificationCodeRepository.delete(verificationCode);
                userRepository.delete(user);
                System.out.println("OTP expired. Registration cancelled.");
                throw new InvalidCredentialsException("OTP expired. Registration cancelled.");
            }

            throw new InvalidCredentialsException("wrong otp...");
        }


        verificationCodeRepository.delete(verificationCode);

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);
        Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);


        Cart cart = new Cart();
        cart.setUser(user);
        cartRepository.save(cart);

        AuthResponse response = new AuthResponse();
        response.setMessage("verified otp");
        response.setJwt(jwtUtils.generateToken(userDetails));
        response.setRole(user.getRole().name());
        return response;
    }






}
