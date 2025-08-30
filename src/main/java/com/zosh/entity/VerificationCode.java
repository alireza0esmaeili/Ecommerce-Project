package com.zosh.entity;


import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@EqualsAndHashCode
public class VerificationCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String otp;


    private String email;


    @OneToOne
    private User user;


    @OneToOne
    private Seller seller;

    private LocalDateTime createdAt = LocalDateTime.now();


}
