package com.zosh.entity;


import com.zosh.enums.PaymentMethod;
import com.zosh.enums.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@EqualsAndHashCode
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long amount;


    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;


    private PaymentMethod paymentMethod;


    private String paymentLinkId;


    @ManyToOne
    private User user;


    @OneToMany
    private Set<Order> orders = new HashSet<>();




}
