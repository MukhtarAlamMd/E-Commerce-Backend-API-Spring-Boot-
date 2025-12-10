package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.entity.Inventory;
import com.ecom.E_Commerce.Backend.repository.InventoryRepository;
import com.ecom.E_Commerce.Backend.service.InventoryService;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public Inventory updateStock(Long productId, Long quantity) {
        Inventory inventory = inventoryRepository.findByProductId(productId);
        
        if (inventory == null) {
            inventory = new Inventory();
            inventory.setProductId(productId);
            inventory.setQuantity(quantity);
        } else {
            inventory.setQuantity(quantity);
        }

        return inventoryRepository.save(inventory);
    }

    @Override
    public Inventory getStock(Long productId) {
        return inventoryRepository.findByProductId(productId);
    }

    @Override
    public Inventory reduceStock(Long productId, Long quantity) {
        Inventory inventory = inventoryRepository.findByProductId(productId);

        if (inventory == null || inventory.getQuantity() < quantity) {
            throw new RuntimeException("Stock not available");
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);

        return inventoryRepository.save(inventory);
    }
}
