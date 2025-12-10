package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.entity.User;
import com.ecom.E_Commerce.Backend.entity.Wishlist;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.repository.WishlistRepository;
import com.ecom.E_Commerce.Backend.service.WishlistService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public WishlistServiceImpl(WishlistRepository wishlistRepository,
                               UserRepository userRepository,
                               ProductRepository productRepository) {

        this.wishlistRepository = wishlistRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    public String addToWishlist(Long userId, Long productId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        boolean exists = wishlistRepository.findByUserAndProduct(user, product).isPresent();
        if (exists)
            return "Product already exists in wishlist";

        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setProduct(product);

        wishlistRepository.save(wishlist);

        return "Product added to wishlist";
    }

    @Override
    public List<Wishlist> getWishlist(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return wishlistRepository.findByUser(user);
    }

    @Override
    public String removeFromWishlist(Long userId, Long wishlistId) {

        wishlistRepository.deleteById(wishlistId);

        return "Wishlist item removed";
    }
}
