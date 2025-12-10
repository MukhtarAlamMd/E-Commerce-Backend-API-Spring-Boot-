package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String action;       // e.g., "PRODUCT_UPDATE", "ORDER_CANCEL"
    private String description;  // "Order #24 status updated to SHIPPED"
    private LocalDateTime timestamp = LocalDateTime.now();
}
