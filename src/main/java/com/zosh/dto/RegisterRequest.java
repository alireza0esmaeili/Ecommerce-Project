package com.zosh.dto;

import lombok.Getter;

@Getter
public class RegisterRequest {

    private String fullName;

    private String mobile;

    private String email;

    private String password;

    private String otp;
}
