package com.zosh.entity;


import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode
public class SellerReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne
    private Seller seller;


    private Long totalEarnings = 0L;


    private Long totalSales = 0L;


    private Long totalRefunds = 0L;


    private Long totalTax = 0L;


    private Long netEarnings = 0L;


    private Integer totalOrders = 0;


    private Integer cancelledOrders = 0;


    private Integer totalTransactions = 0;



}
