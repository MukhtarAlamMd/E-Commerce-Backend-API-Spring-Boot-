package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class CouponRequest {
    private String code;
    private Double discountPercent;
    private Double maxDiscount;
    private String expiryDate; // Format: YYYY-MM-DD
}
