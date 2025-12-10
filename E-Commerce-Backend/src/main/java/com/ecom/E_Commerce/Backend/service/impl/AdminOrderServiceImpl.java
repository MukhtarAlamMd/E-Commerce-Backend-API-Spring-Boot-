package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.OrderResponse;
import com.ecom.E_Commerce.Backend.entity.Order;
import com.ecom.E_Commerce.Backend.repository.OrderRepository;
import com.ecom.E_Commerce.Backend.service.AdminOrderService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AdminOrderServiceImpl implements AdminOrderService {

    private final OrderRepository orderRepo;

    public AdminOrderServiceImpl(OrderRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    @Override
    public List<OrderResponse> getAllOrders(int page, int size) {
        Page<Order> orders = orderRepo.findAll(PageRequest.of(page, size));
        return orders.stream().map(this::mapToResponse).toList();
    }

    @Override
    public OrderResponse updateOrderStatus(Long orderId, String status) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        orderRepo.save(order);

        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order) {
        OrderResponse res = new OrderResponse();
        res.setOrderId(order.getId());
        res.setProductName(order.getProduct().getProductName());
        res.setUserName(order.getUser().getFullName());
        res.setAmount(order.getTotalAmount());
        res.setStatus(order.getStatus());
        return res;
    }
}
