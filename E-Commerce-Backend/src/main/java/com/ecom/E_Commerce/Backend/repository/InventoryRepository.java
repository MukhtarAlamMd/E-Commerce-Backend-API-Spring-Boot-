package com.ecom.E_Commerce.Backend.repository;

import com.ecom.E_Commerce.Backend.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    Inventory findByProductId(Long productId);
}
