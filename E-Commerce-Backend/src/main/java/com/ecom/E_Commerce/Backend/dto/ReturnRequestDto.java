package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class ReturnRequestDto {
    private Long orderId;
    private Long userId;
    private Double amount;   // amount to refund (optional: if null, take full order total)
    private String reason;
}
