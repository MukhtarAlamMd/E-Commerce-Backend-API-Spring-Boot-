package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.entity.Cart;
import com.ecom.E_Commerce.Backend.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService){
        this.cartService = cartService;
    }

    @PostMapping("/add/{userId}/{productId}/{qty}")
    public String add(@PathVariable Long userId,
                      @PathVariable Long productId,
                      @PathVariable int qty) {
        return cartService.addToCart(userId, productId, qty);
    }

    @GetMapping("/get/{userId}")
    public List<Cart> get(@PathVariable Long userId){
        return cartService.getCart(userId);
    }

    @PutMapping("/update/{cartId}/{qty}")
    public String update(@PathVariable Long cartId, @PathVariable int qty){
        return cartService.updateQuantity(cartId, qty);
    }

    @DeleteMapping("/remove/{userId}/{productId}")
    public String remove(@PathVariable Long userId, @PathVariable Long productId){
        return cartService.removeItem(userId, productId);
    }

    @GetMapping("/total/{userId}")
    public double cartTotal(@PathVariable Long userId){
        return cartService.getCartTotal(userId);
    }
}
