package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.CouponRequest;
import com.ecom.E_Commerce.Backend.dto.CouponResponse;
import com.ecom.E_Commerce.Backend.entity.Coupon;
import com.ecom.E_Commerce.Backend.repository.CouponRepository;
import com.ecom.E_Commerce.Backend.service.CouponService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;

    public CouponServiceImpl(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Override
    public String createCoupon(CouponRequest request) {
        Coupon c = new Coupon();
        c.setCode(request.getCode());
        c.setDiscountPercent(request.getDiscountPercent());
        c.setMaxDiscount(request.getMaxDiscount());
        c.setExpiryDate(LocalDate.parse(request.getExpiryDate()));
        couponRepository.save(c);
        return "Coupon Created Successfully!";
    }

    @Override
    public List<?> getAllCoupons() {
        return couponRepository.findAll();
    }

    @Override
    public CouponResponse applyCoupon(String code, Double amount) {

        Coupon coupon = couponRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Invalid Coupon"));

        if (!coupon.getActive()) {
            throw new RuntimeException("Coupon is not active!");
        }

        if (coupon.getExpiryDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Coupon expired!");
        }

        Double discount = (amount * coupon.getDiscountPercent()) / 100;

        if (discount > coupon.getMaxDiscount()) {
            discount = coupon.getMaxDiscount();
        }

        Double finalAmount = amount - discount;

        CouponResponse response = new CouponResponse();
        response.setCouponCode(code);
        response.setDiscountAmount(discount);
        response.setFinalAmount(finalAmount);
        return response;
    }
}
