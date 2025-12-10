package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.dto.AuthRequest;
import com.ecom.E_Commerce.Backend.dto.AuthResponse;
import com.ecom.E_Commerce.Backend.entity.User;

import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.util.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;  // ✅ FIX
    private final JwtUtils jwtUtils;

    public AuthController(AuthenticationManager authenticationManager,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder,   // ✅ FIX
                          JwtUtils jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;     // ✅ FIX
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        // Hash password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Role handling
        if (user.getRole() == null || user.getRole().equalsIgnoreCase("ADMIN")) {
            user.setRole("ROLE_ADMIN");
        } else {
            user.setRole("ROLE_USER");
        }

        return userRepository.save(user);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();

        String token = jwtUtils.generateToken(user.getUsername(), user.getRole());

        return new AuthResponse(token,user.getUsername(),user.getRole());
    }
}
