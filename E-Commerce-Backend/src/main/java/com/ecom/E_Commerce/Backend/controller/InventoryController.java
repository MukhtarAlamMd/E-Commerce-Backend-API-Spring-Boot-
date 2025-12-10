package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.entity.Inventory;
import com.ecom.E_Commerce.Backend.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/update")
    public Inventory updateStock(@RequestParam Long productId, @RequestParam Long quantity) {
        return inventoryService.updateStock(productId, quantity);
    }

    @GetMapping("/{productId}")
    public Inventory getStock(@PathVariable Long productId) {
        return inventoryService.getStock(productId);
    }
}
