package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.AuthRequest;
import com.ecom.E_Commerce.Backend.dto.AuthResponse;
import com.ecom.E_Commerce.Backend.dto.RegisterRequest;
import com.ecom.E_Commerce.Backend.entity.RefreshToken;
import com.ecom.E_Commerce.Backend.entity.User;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.util.JwtUtils;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class AuthService {

    private final AuthenticationManager authManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final RefreshTokenService refreshTokenService;

    public AuthService(AuthenticationManager authManager, UserRepository userRepository,
                       PasswordEncoder passwordEncoder, JwtUtils jwtUtils,
                       RefreshTokenService refreshTokenService) {
        this.authManager = authManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.refreshTokenService = refreshTokenService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest req) {

        if (userRepository.existsByUsername(req.getName()))
            throw new RuntimeException("Username already exists");

        User user = User.builder()
                .username(req.getName())
                .password(passwordEncoder.encode(req.getPassword()))
                .email(req.getEmail())
                .fullName(req.getName())
                .role(req.getRole() == null ? "ROLE_USER" : req.getRole())
                .build();

        userRepository.save(user);

        String access = jwtUtils.generateToken(user.getUsername(), user.getRole());

        // FIX → pass userId
        RefreshToken rt = refreshTokenService.createRefreshToken(user.getId());

        return new AuthResponse(access, rt.getToken(), "Bearer");
    }

    public AuthResponse login(AuthRequest req) {

        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );

        User user = userRepository.findByUsername(req.getUsername()).orElseThrow();

        String access = jwtUtils.generateToken(user.getUsername(), user.getRole());

        // FIX → pass userId
        RefreshToken rt = refreshTokenService.createRefreshToken(user.getId());

        return new AuthResponse(access, rt.getToken(), "Bearer");
    }

    public AuthResponse refreshToken(String refreshToken) {

        RefreshToken rt = refreshTokenService.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (rt.getExpiryDate().isBefore(Instant.now()))
            throw new RuntimeException("Refresh token expired");

        User user = rt.getUser();

        String access = jwtUtils.generateToken(user.getUsername(), user.getRole());

        // FIX → pass userId
        RefreshToken newRt = refreshTokenService.createRefreshToken(user.getId());

        return new AuthResponse(access, newRt.getToken(), "Bearer");
    }

    public void logout(String refreshToken) {

        RefreshToken rt = refreshTokenService.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        // FIX → pass userId
        refreshTokenService.deleteByUserId(rt.getUser().getId());
    }
}
