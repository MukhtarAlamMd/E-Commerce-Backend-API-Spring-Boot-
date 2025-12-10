package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.entity.Inventory;

public interface InventoryService {

    Inventory updateStock(Long productId, Long quantity);

    Inventory getStock(Long productId);

    Inventory reduceStock(Long productId, Long quantity);
}
