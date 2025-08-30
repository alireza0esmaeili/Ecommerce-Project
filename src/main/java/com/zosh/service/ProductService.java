package com.zosh.service;

import com.zosh.dto.ProductCreateRequest;
import com.zosh.entity.Product;
import com.zosh.entity.Seller;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {


    Product create(ProductCreateRequest request, Seller seller);

    void deleteProduct(Long productId);

    Product updateProduct(Long productId, Product product);

    Product findByProductId(Long productId);

    List<Product> searchProducts(String query);

    Page<Product> getAllProducts(
            String category,
            String brands,
            String color,
            String sizes,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort,
            String stock,
            Integer pageNumber
    );

    List<Product> getProductsBySellerId(Long sellerId);




}
