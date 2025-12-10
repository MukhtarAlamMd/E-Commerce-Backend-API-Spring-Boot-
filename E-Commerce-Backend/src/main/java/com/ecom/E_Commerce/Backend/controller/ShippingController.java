package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.dto.ShippingRequest;
import com.ecom.E_Commerce.Backend.dto.ShippingResponse;
import com.ecom.E_Commerce.Backend.service.ShippingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    private final ShippingService shippingService;

    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    @PostMapping("/create")
    public ResponseEntity<ShippingResponse> createShipping(@RequestBody ShippingRequest request) {
        return ResponseEntity.ok(shippingService.createShipping(request));
    }

    @PutMapping("/update-status/{id}")
    public ResponseEntity<ShippingResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(shippingService.updateStatus(id, status));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ShippingResponse> getShipping(@PathVariable Long orderId) {
        return ResponseEntity.ok(shippingService.getShippingByOrder(orderId));
    }
}
