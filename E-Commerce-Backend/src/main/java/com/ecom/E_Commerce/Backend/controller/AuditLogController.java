package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.entity.AuditLog;
import com.ecom.E_Commerce.Backend.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/audit")
public class AuditLogController {

    private final AuditLogRepository repository;

    public AuditLogController(AuditLogRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AuditLog> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{userId}")
    public List<AuditLog> getByUser(@PathVariable Long userId) {
        return repository.findByUserId(userId);
    }
}
