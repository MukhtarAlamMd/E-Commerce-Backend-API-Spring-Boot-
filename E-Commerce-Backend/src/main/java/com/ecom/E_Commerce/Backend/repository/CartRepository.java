package com.ecom.E_Commerce.Backend.repository;

import com.ecom.E_Commerce.Backend.entity.Cart;
import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserId(Long userId);
    Cart findByUserAndProduct(User user, Product product);

    List<Cart> findByUser(User user);

    void deleteByUserAndProduct(User user, Product product);
}

