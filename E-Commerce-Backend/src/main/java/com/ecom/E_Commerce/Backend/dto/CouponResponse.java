package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class CouponResponse {
    private String couponCode;
    private Double discountAmount;
    private Double finalAmount;
}
