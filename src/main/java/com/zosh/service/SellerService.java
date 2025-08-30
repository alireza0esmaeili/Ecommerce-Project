package com.zosh.service;

import com.zosh.entity.Seller;
import com.zosh.enums.AccountStatus;

import java.util.List;

public interface SellerService {


    Seller getSellerProfile(String jwt);

    Seller createSeller(Seller request);

    Seller getSellerById(Long sellerId);

    Seller getSellerByEmail(String email);

    List<Seller> getAllSeller(AccountStatus status);

    Seller updateSeller(Long sellerId, Seller request);

    void deleteSeller(Long sellerId);

    Seller verifyEmail(String email, String otp);

    Seller updateSellerAccountStatus(Long sellerId, AccountStatus status);


}
