package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.entity.Wishlist;

import java.util.List;

public interface WishlistService {

    String addToWishlist(Long userId, Long productId);

    List<Wishlist> getWishlist(Long userId);

    String removeFromWishlist(Long userId, Long wishlistId);
}
