package com.ecom.E_Commerce.Backend.service;

public interface AuditLogService {
    void log(Long userId, String action, String description);
}
