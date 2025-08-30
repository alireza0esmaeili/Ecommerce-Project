package com.zosh.controller;

import com.zosh.dto.ProductCreateRequest;
import com.zosh.entity.Product;
import com.zosh.entity.Seller;
import com.zosh.service.ProductService;
import com.zosh.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sellers/product")
public class SellerProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private SellerService sellerService;

    @GetMapping("/{sellerId}")
    public ResponseEntity<List<Product>> getProductBySellerId(@PathVariable Long sellerId){

        List<Product> products = productService.getProductsBySellerId(sellerId);
        return ResponseEntity.ok(products);
    }


    @PostMapping("/create")
    public ResponseEntity<Product> createProduct(@RequestBody ProductCreateRequest request, @RequestHeader("Authorization") String jwt){

        Seller seller = sellerService.getSellerProfile(jwt.substring(7));
        Product products = productService.create(request, seller);
        return ResponseEntity.ok(products);
    }


}
