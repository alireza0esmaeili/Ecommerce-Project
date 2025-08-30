package com.zosh.repository;

import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;
import com.zosh.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);
}
