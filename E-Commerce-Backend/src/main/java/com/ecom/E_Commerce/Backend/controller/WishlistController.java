package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.entity.Wishlist;
import com.ecom.E_Commerce.Backend.service.WishlistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @PostMapping("/add/{userId}/{productId}")
    public String addToWishlist(@PathVariable Long userId, @PathVariable Long productId) {
        return wishlistService.addToWishlist(userId, productId);
    }

    @GetMapping("/{userId}")
    public List<Wishlist> getWishlist(@PathVariable Long userId) {
        return wishlistService.getWishlist(userId);
    }

    @DeleteMapping("/remove/{userId}/{wishlistId}")
    public String removeFromWishlist(@PathVariable Long userId,
                                     @PathVariable Long wishlistId) {
        return wishlistService.removeFromWishlist(userId, wishlistId);
    }
}
