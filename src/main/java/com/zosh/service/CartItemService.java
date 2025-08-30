package com.zosh.service;

import com.zosh.entity.CartItem;

public interface CartItemService {

    CartItem updateCartItem(Long userId, Long cartItemId, CartItem cartItem);

    void removeCartItem(Long userId, Long cartItemId);

    CartItem findCartItemById(Long cartItemId);

}
