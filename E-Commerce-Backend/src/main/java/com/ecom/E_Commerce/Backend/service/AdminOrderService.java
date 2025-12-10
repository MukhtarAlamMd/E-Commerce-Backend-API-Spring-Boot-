package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.OrderResponse;

import java.util.List;

public interface AdminOrderService {
    List<OrderResponse> getAllOrders(int page, int size);
    OrderResponse updateOrderStatus(Long orderId, String status);
}
