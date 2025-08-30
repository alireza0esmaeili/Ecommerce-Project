package com.zosh.entity;


import com.zosh.enums.OrderStatus;
import com.zosh.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@EqualsAndHashCode
public class Order {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String orderId;


    @ManyToOne
    private User user;


    private Long sellerId;


    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();


    @ManyToOne
    private Address shippingAddress;


    @Embedded
    private PaymentDetails paymentDetails = new PaymentDetails();


    private Double totalMrpPrice;


    private Integer totalSellingPrice;


    private Integer discount;


    private OrderStatus orderStatus;


    private Integer totalItem;


    private PaymentStatus paymentStatus = PaymentStatus.PENDING;



    private LocalDateTime orderDate = LocalDateTime.now();


    private LocalDateTime deliverDate = orderDate.plusDays(7);








}
