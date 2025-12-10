package com.ecom.E_Commerce.Backend.repository;

import com.ecom.E_Commerce.Backend.entity.RefreshToken;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    // Add this method to find refresh token by user ID
    Optional<RefreshToken> findByUserId(Long userId);

    // Optional: to delete by token
    void deleteByToken(String token);
    Optional<RefreshToken> findByToken(String token);
    void deleteByUserId(Long userId);

}
