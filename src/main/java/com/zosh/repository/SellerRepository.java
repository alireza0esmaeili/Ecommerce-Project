package com.zosh.repository;

import com.zosh.entity.Seller;
import com.zosh.enums.AccountStatus;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    Seller findByEmail(@Email String email);

    boolean existsSellerByEmail(@Email String email);

    List<Seller> findByAccountStatus(AccountStatus accountStatus);
}
