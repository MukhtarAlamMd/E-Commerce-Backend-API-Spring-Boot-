package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.dto.ReturnRequestDto;
import com.ecom.E_Commerce.Backend.dto.ReturnResponseDto;
import com.ecom.E_Commerce.Backend.entity.ReturnStatus;
import com.ecom.E_Commerce.Backend.service.ReturnService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/returns")
public class ReturnController {

    private final ReturnService returnService;

    public ReturnController(ReturnService returnService) {
        this.returnService = returnService;
    }

    // User applies for return
    @PostMapping("/apply")
    public ResponseEntity<ReturnResponseDto> applyReturn(@RequestBody ReturnRequestDto dto) {
        return ResponseEntity.ok(returnService.applyReturn(dto));
    }

    // Admin updates status. If status==REFUNDED, service will attempt refund.
    @PutMapping("/update-status/{returnId}/{status}")
    public ResponseEntity<ReturnResponseDto> updateStatus(
            @PathVariable Long returnId,
            @PathVariable ReturnStatus status,
            @RequestParam(required = false) String adminNote) throws Exception {

        return ResponseEntity.ok(returnService.updateStatus(returnId, status, adminNote));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReturnResponseDto>> getUserReturns(@PathVariable Long userId) {
        return ResponseEntity.ok(returnService.getReturnsByUser(userId));
    }

    @GetMapping
    public ResponseEntity<List<ReturnResponseDto>> getAllReturns() {
        return ResponseEntity.ok(returnService.getAllReturns());
    }
}
