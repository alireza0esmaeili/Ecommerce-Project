package com.zosh.service;

import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;
import com.zosh.entity.Product;
import com.zosh.entity.User;

public interface CartService {

    CartItem addCartItem(User user, Product product, String size, Integer quantity);

    Cart findUserCart(User user);

}
