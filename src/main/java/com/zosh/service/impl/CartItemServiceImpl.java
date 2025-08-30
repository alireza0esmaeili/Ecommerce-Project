package com.zosh.service.impl;

import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;
import com.zosh.entity.User;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.CartItemRepository;
import com.zosh.repository.CartRepository;
import com.zosh.service.CartItemService;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CartItemServiceImpl implements CartItemService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private CartRepository cartRepository;




    @Override
    public CartItem updateCartItem(Long userId, Long cartItemId, CartItem cartItem) {

        CartItem item = findCartItemById(cartItemId);

        User cartItemUser = item.getCart().getUser();

        if (cartItemUser.getId().equals(userId)){

            item.setQuantity(cartItem.getQuantity());
            item.setMrpPrice(item.getQuantity() * item.getProduct().getMrpPrice());
            item.setSellingPrice(item.getQuantity() * item.getProduct().getSellingPrice());
            return cartItemRepository.save(item);
        }

        throw new InvalidCredentialsException("you can't update this cart item");
    }

    @Override
    public void removeCartItem(Long userId, Long cartItemId) {

        CartItem cartItem = findCartItemById(cartItemId);

        User cartItemUser = cartItem.getCart().getUser();

        if (cartItemUser.getId().equals(userId)){
            cartItemRepository.delete(cartItem);
        }
        throw new InvalidCredentialsException("you can't delete this cart item");
    }

    @Override
    public CartItem findCartItemById(Long cartItemId) {

        return cartItemRepository.findById(cartItemId).orElseThrow(() -> new NotFoundException("cart item not found"));
    }
}
