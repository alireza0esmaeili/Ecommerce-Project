package com.zosh.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@EqualsAndHashCode
public class Category {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;


    @NotNull
    @Column(unique = true)
    private String categoryId;


    @ManyToOne
    private Category percentCategory;


    @NotNull
    private Integer level;



}
