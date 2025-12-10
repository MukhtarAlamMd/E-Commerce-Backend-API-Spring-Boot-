package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.entity.Cart;
import com.ecom.E_Commerce.Backend.entity.User;
import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.repository.CartRepository;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.service.CartService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    public CartServiceImpl(CartRepository cartRepo, UserRepository userRepo, ProductRepository productRepo) {
        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
        this.productRepo = productRepo;
    }

    @Override
    public String addToCart(Long userId, Long productId, int qty) {

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));

        Cart existing = cartRepo.findByUserAndProduct(user, product);

        if(existing != null){
            existing.setQuantity(existing.getQuantity() + qty);
            existing.setTotalPrice(existing.getQuantity() * product.getPrice());
            cartRepo.save(existing);
            return "Quantity Updated Successfully";
        }

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(qty);
        cart.setTotalPrice(qty * product.getPrice());
        cartRepo.save(cart);

        return "Added to Cart Successfully";
    }

    @Override
    public List<Cart> getCart(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return cartRepo.findByUser(user);
    }

    @Override
    public String updateQuantity(Long cartId, int qty) {
        Cart cart = cartRepo.findById(cartId).orElseThrow(() -> new RuntimeException("Cart Item not found"));
        cart.setQuantity(qty);
        cart.setTotalPrice(cart.getProduct().getPrice() * qty);
        cartRepo.save(cart);
        return "Cart Updated Successfully";
    }

    @Override
    public String removeItem(Long userId, Long productId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        cartRepo.deleteByUserAndProduct(user, product);
        return "Item Removed from Cart";
    }

    @Override
    public double getCartTotal(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Cart> items = cartRepo.findByUser(user);

        return items.stream().mapToDouble(Cart::getTotalPrice).sum();
    }
}
