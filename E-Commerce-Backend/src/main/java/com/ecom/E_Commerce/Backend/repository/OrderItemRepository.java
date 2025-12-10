package com.ecom.E_Commerce.Backend.repository;

import com.ecom.E_Commerce.Backend.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
