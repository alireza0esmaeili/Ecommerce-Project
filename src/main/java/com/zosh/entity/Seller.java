package com.zosh.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.zosh.enums.AccountStatus;
import com.zosh.enums.USER_ROLE;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String sellerName;


    private String mobile;


    @Column(unique = true, nullable = false)
    @Email
    private String email;


    @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    private String password;


    @Embedded
    private BusinessDetails businessDetails = new BusinessDetails();


    @Embedded
    private BankDetails bankDetails = new BankDetails();


    @OneToOne(cascade = CascadeType.ALL)
    private Address pickupAddress = new Address();


    private String GSTIN;


    private USER_ROLE role = USER_ROLE.ROLE_SELLER;


    private Boolean isEmailVerified = false;


    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus = AccountStatus.PENDING_VERIFICATION;

}
