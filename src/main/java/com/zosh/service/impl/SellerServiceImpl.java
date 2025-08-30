package com.zosh.service.impl;

import com.zosh.entity.Address;
import com.zosh.entity.Seller;
import com.zosh.enums.AccountStatus;
import com.zosh.exceptions.AlreadyExistException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.AddressRepository;
import com.zosh.repository.SellerRepository;
import com.zosh.security.JwtUtils;
import com.zosh.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SellerServiceImpl implements SellerService {

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private AddressRepository addressRepository;


    @Override
    public Seller getSellerProfile(String jwt) {

        String email = jwtUtils.extractUsername(jwt);
        return getSellerByEmail(email);
    }

    @Override
    public Seller createSeller(Seller request) {

        if (sellerRepository.existsSellerByEmail(request.getEmail())) throw new AlreadyExistException("seller already exist with email : " + request.getEmail());

        Address address = addressRepository.save(request.getPickupAddress());

        Seller seller = new Seller();
        seller.setSellerName(request.getSellerName());
        seller.setMobile(request.getMobile());
        seller.setEmail(request.getEmail());
        seller.setPassword(request.getPassword());
        seller.setBusinessDetails(request.getBusinessDetails());
        seller.setBankDetails(request.getBankDetails());
        seller.setPickupAddress(address);
        seller.setGSTIN(request.getGSTIN());

        return sellerRepository.save(seller);
    }

    @Override
    public Seller getSellerById(Long sellerId) {

        Seller seller = sellerRepository.findById(sellerId).orElseThrow(() -> new NotFoundException("seller not found with id : " + sellerId));
        return seller;
    }

    @Override
    public Seller getSellerByEmail(String email) {

        Seller seller = sellerRepository.findByEmail(email);
        if (seller == null) throw new NotFoundException("seller not found with email : "+ email);
        return seller;
    }

    @Override
    public List<Seller> getAllSeller(AccountStatus status) {
        return sellerRepository.findByAccountStatus(status);
    }

    @Override
    public Seller updateSeller(Long sellerId, Seller request) {

        Seller seller = getSellerById(sellerId);

        if (request.getSellerName() != null) seller.setSellerName(request.getSellerName());
        if (request.getMobile() != null) seller.setMobile(request.getMobile());
        if (request.getEmail() != null) seller.setEmail(request.getEmail());
        if (request.getBusinessDetails() != null) seller.setBusinessDetails(request.getBusinessDetails());
        if (request.getBankDetails() != null) seller.setBankDetails(request.getBankDetails());
        if (request.getPickupAddress() != null) seller.setPickupAddress(request.getPickupAddress());
        if (request.getGSTIN() != null) seller.setGSTIN(request.getGSTIN());

        return sellerRepository.save(seller);
    }

    @Override
    public void deleteSeller(Long sellerId) {
        Seller seller = getSellerById(sellerId);
        sellerRepository.delete(seller);
    }

    @Override
    public Seller verifyEmail(String email, String otp) {

        Seller seller = getSellerByEmail(email);
        seller.setIsEmailVerified(true);
        return sellerRepository.save(seller);
    }

    @Override
    public Seller updateSellerAccountStatus(Long sellerId, AccountStatus status) {

        Seller seller = getSellerById(sellerId);
        seller.setAccountStatus(status);
        return sellerRepository.save(seller);
    }
}
