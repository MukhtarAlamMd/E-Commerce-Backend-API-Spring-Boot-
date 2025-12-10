package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.dto.CouponRequest;
import com.ecom.E_Commerce.Backend.dto.CouponResponse;
import com.ecom.E_Commerce.Backend.service.CouponService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coupons")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody CouponRequest request) {
        return ResponseEntity.ok(couponService.createCoupon(request));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(couponService.getAllCoupons());
    }

    @GetMapping("/apply/{code}/{amount}")
    public ResponseEntity<CouponResponse> apply(
            @PathVariable String code,
            @PathVariable Double amount) {

        return ResponseEntity.ok(couponService.applyCoupon(code, amount));
    }
}
