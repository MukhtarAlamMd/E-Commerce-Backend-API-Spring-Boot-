package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class ReturnRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // which order the return belongs to
    @ManyToOne
    private Order order;

    // user who requested
    @ManyToOne
    private User user;

    private Double amount;           // amount requested to refund (can be full or partial)
    private String reason;

    @Enumerated(EnumType.STRING)
    private ReturnStatus status = ReturnStatus.PENDING;

    private String adminNote;        // filled by admin

    private LocalDateTime requestedAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
}
