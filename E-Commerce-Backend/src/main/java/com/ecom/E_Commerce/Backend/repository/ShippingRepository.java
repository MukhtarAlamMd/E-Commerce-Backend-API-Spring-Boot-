package com.ecom.E_Commerce.Backend.repository;

import com.ecom.E_Commerce.Backend.entity.Shipping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShippingRepository extends JpaRepository<Shipping, Long> {

    Shipping findByOrderId(Long orderId);
}
