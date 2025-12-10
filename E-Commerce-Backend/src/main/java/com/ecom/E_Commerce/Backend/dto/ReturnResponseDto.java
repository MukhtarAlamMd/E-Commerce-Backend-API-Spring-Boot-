package com.ecom.E_Commerce.Backend.dto;

import com.ecom.E_Commerce.Backend.entity.ReturnStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReturnResponseDto {
    private Long id;
    private Long orderId;
    private Long userId;
    private Double amount;
    private String reason;
    private ReturnStatus status;
    private String adminNote;
    private LocalDateTime requestedAt;
    private LocalDateTime updatedAt;
}
