package com.zosh.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @JsonIgnore
    @ManyToOne
    private Order order;


    @ManyToOne
    private Product product;


    private String size;


    private Integer quantity;


    private Integer mrpPrice;


    private Integer sellingPrice;


    private Long userId;









}
