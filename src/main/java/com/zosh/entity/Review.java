package com.zosh.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@EqualsAndHashCode
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String reviewText;


    @Column(nullable = false)
    private Double rating;


    @ElementCollection
    private List<String> productImages;


    @JsonIgnore
    @ManyToOne
    private Product product;


    @ManyToOne
    private User user;


    @CreationTimestamp
    private LocalDateTime createdAt;

}
