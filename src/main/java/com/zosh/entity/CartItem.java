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
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JsonIgnore
    private Cart cart;


    @ManyToOne
    private Product product;


    private String size;


    private Integer quantity = 1;


    private Integer mrpPrice;


    private Integer sellingPrice;


    private Long userId;

}
