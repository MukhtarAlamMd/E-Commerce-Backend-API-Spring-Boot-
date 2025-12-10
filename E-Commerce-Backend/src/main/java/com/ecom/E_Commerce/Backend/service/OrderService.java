package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.OrderRequest;
import com.ecom.E_Commerce.Backend.entity.Order;

public interface OrderService {
    Order createOrder(OrderRequest orderRequest);


    Order placeOrder(Long userId);

    Order getOrder(Long orderId);

    Order getOrdersForUser(Long userId);
}
