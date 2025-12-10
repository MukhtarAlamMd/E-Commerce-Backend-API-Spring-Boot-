package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.dto.UserResponse;
import com.ecom.E_Commerce.Backend.service.AdminUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> listUsers() {
        return ResponseEntity.ok(adminUserService.getAllUsers());
    }

    @PutMapping("/{userId}/toggle")
    public ResponseEntity<UserResponse> toggleUser(@PathVariable Long userId) {
        return ResponseEntity.ok(adminUserService.toggleUserActive(userId));
    }

    @GetMapping("/search/{email}")
    public ResponseEntity<UserResponse> searchUser(@PathVariable String email) {
        return ResponseEntity.ok(adminUserService.getUserByEmail(email));
    }
}
