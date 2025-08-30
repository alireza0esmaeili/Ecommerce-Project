package com.zosh.controller;


import com.zosh.dto.Response;
import com.zosh.entity.Seller;
import com.zosh.entity.VerificationCode;
import com.zosh.enums.AccountStatus;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.repository.VerificationCodeRepository;
import com.zosh.service.EmailService;
import com.zosh.service.SellerService;
import com.zosh.utils.OtpUtil;
import jakarta.mail.MessagingException;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers")
public class SellerController {

    @Autowired
    private SellerService sellerService;
    @Autowired
    private VerificationCodeRepository verificationCodeRepository;
    @Autowired
    private EmailService emailService;


    @GetMapping("/profile")
    public ResponseEntity<Seller> getSellerProfile(@RequestHeader("Authorization") String jwt){

        if (!jwt.isEmpty() && jwt.startsWith("Bearer ")){

            jwt = jwt.substring(7);
        }
        else throw new InvalidCredentialsException("invalid token ...");

        Seller seller = sellerService.getSellerProfile(jwt);
        return ResponseEntity.ok(seller);
    }

    @PostMapping("/create")
    public ResponseEntity<Seller> createSeller(@RequestBody Seller request) throws MessagingException {

        String otp = OtpUtil.generateOtp();

        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(otp);
        verificationCode.setEmail(request.getEmail());
        verificationCodeRepository.save(verificationCode);

        String subject = "Zosh Bazaaer Email Verification Code";
        String text = "Welcome to Zosh Bazaar, verify your account, code : " + otp;

        emailService.sendVerificationOtpEmail(request.getEmail(), verificationCode.getOtp(), subject, text);


        Seller seller = sellerService.createSeller(request);
        return ResponseEntity.ok(seller);
    }

    @GetMapping("/{sellerId}")
    public ResponseEntity<Seller> getSellerById(@PathVariable Long sellerId){

        Seller seller = sellerService.getSellerById(sellerId);
        return ResponseEntity.ok(seller);
    }

    @GetMapping("/seller-by-email")
    public ResponseEntity<Seller> getSellerByEmail(@RequestParam String email){

        Seller seller = sellerService.getSellerByEmail(email);
        return ResponseEntity.ok(seller);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Seller>> getAllSeller(@RequestParam AccountStatus status){

        List<Seller> seller = sellerService.getAllSeller(status);
        return ResponseEntity.ok(seller);
    }

    @PutMapping("/update/{sellerId}")
    public ResponseEntity<Seller> updateSeller(@PathVariable Long sellerId, @RequestBody Seller request){

        Seller seller = sellerService.updateSeller(sellerId, request);
        return ResponseEntity.ok(seller);
    }


    @DeleteMapping("/delete/{sellerId}")
    public ResponseEntity<Response> deleteSeller(@PathVariable Long sellerId){

        sellerService.deleteSeller(sellerId);
        Response response = new Response();
        response.setMessage("seller deleted successfully");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/verify-email")
    public ResponseEntity<Seller> verifyEmail(@RequestParam String email, @RequestParam String otp){

        VerificationCode verificationCode = verificationCodeRepository.findByOtp(otp);
        if (verificationCode == null || !verificationCode.getOtp().equals(otp)){

//            Seller seller = sellerService.getSellerByEmail(email);
//            sellerService.deleteSeller(seller.getId());
//            verificationCodeRepository.delete(verificationCode);
            throw new InvalidCredentialsException("wrong otp...");
        }

        Seller seller = sellerService.verifyEmail(email, otp);

        verificationCodeRepository.delete(verificationCode);

        return ResponseEntity.ok(seller);
    }


    @PutMapping("/update-status/{sellerId}")
    public ResponseEntity<Seller> updateSellerAccountStatus(@PathVariable Long sellerId, @RequestParam AccountStatus status){

        Seller seller = sellerService.updateSellerAccountStatus(sellerId, status);
        return ResponseEntity.ok(seller);
    }

}
