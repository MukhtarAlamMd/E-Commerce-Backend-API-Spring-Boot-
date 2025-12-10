package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.UserResponse;

import java.util.List;

public interface AdminUserService {
    List<UserResponse> getAllUsers();
    UserResponse toggleUserActive(Long userId);
    UserResponse getUserByEmail(String email);
}
