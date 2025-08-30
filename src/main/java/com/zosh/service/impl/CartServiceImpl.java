package com.zosh.service.impl;

import com.zosh.entity.Cart;
import com.zosh.entity.CartItem;
import com.zosh.entity.Product;
import com.zosh.entity.User;
import com.zosh.repository.CartItemRepository;
import com.zosh.repository.CartRepository;
import com.zosh.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public CartItem addCartItem(User user, Product product, String size, Integer quantity) {

        Cart cart = findUserCart(user);

        CartItem isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);

        if (isPresent == null){

            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setUserId(user.getId());

            Integer totalPrice = quantity * item.getSellingPrice();
            item.setSellingPrice(totalPrice);

            cart.getCartItems().add(item);
            item.setCart(cart);

            return cartItemRepository.save(item);
        }

        return isPresent;
    }

    @Override
    public Cart findUserCart(User user) {

        Cart cart = cartRepository.findByUser_Id(user.getId());

        Integer totalPrice = 0;
        Integer totalDiscountedPrice = 0;
        Integer totalItem = 0;

        for (CartItem cartItem : cart.getCartItems()){

            totalPrice += cartItem.getMrpPrice();
            totalDiscountedPrice += cartItem.getSellingPrice();
            totalItem += cartItem.getQuantity();
        }

        cart.setTotalMrpPrice(totalPrice);
        cart.setTotalSellingPrice(totalDiscountedPrice);
        cart.setTotalItem(totalItem);
        cart.setDiscount(calculateDiscountPercentage(totalPrice, totalDiscountedPrice));

        return cart;

    }

    private Integer calculateDiscountPercentage(Integer mrpPrice, Integer sellingPrice) {

        if (mrpPrice <= 0) throw new IllegalArgumentException("Actual price must greater than 0");

        Integer discount = mrpPrice - sellingPrice;
        Integer discountPercentage = (discount / mrpPrice) * 100;
        return discountPercentage;
    }
}
