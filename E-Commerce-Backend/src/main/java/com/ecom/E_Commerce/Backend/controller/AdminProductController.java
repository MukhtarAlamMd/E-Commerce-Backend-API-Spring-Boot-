package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.dto.ProductResponse;
import com.ecom.E_Commerce.Backend.dto.UpdateProductRequest;
import com.ecom.E_Commerce.Backend.service.AdminProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
public class AdminProductController {

    private final AdminProductService adminProductService;

    public AdminProductController(AdminProductService adminProductService) {
        this.adminProductService = adminProductService;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts() {
        return ResponseEntity.ok(adminProductService.getAllProducts());
    }

    @PutMapping("/update")
    public ResponseEntity<ProductResponse> updateProduct(@RequestBody UpdateProductRequest request) {
        return ResponseEntity.ok(adminProductService.updateProduct(request));
    }

    @PutMapping("/{productId}/toggle")
    public ResponseEntity<ProductResponse> toggleStatus(@PathVariable Long productId) {
        return ResponseEntity.ok(adminProductService.toggleActive(productId));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> delete(@PathVariable Long productId) {
        adminProductService.deleteProduct(productId);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
