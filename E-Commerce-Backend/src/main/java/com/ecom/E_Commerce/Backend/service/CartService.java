package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.entity.Cart;
import java.util.List;

public interface CartService {

    String addToCart(Long userId, Long productId, int qty);

    List<Cart> getCart(Long userId);

    String updateQuantity(Long cartId, int qty);

    String removeItem(Long userId, Long productId);

    double getCartTotal(Long userId);
}
