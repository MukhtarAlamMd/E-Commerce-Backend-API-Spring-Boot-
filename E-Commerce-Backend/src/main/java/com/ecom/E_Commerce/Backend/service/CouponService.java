package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.CouponRequest;
import com.ecom.E_Commerce.Backend.dto.CouponResponse;

import java.util.List;

public interface CouponService {

    String createCoupon(CouponRequest request);
    List<?> getAllCoupons();

    CouponResponse applyCoupon(String code, Double orderAmount);
}
