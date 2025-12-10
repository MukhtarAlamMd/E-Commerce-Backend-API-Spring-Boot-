package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.ShippingRequest;
import com.ecom.E_Commerce.Backend.dto.ShippingResponse;
import com.ecom.E_Commerce.Backend.entity.Order;
import com.ecom.E_Commerce.Backend.entity.Shipping;
import com.ecom.E_Commerce.Backend.enums.ShippingStatus;
import com.ecom.E_Commerce.Backend.repository.OrderRepository;
import com.ecom.E_Commerce.Backend.repository.ShippingRepository;
import com.ecom.E_Commerce.Backend.service.ShippingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ShippingServiceImpl implements ShippingService {

    private final ShippingRepository shippingRepository;
    private final OrderRepository orderRepository;

    public ShippingServiceImpl(ShippingRepository shippingRepository, OrderRepository orderRepository) {
        this.shippingRepository = shippingRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public ShippingResponse createShipping(ShippingRequest request) {

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Shipping shipping = new Shipping();
        shipping.setOrder(order);
        shipping.setCourierName(request.getCourierName());
        shipping.setTrackingNumber(UUID.randomUUID().toString());
        shipping.setStatus(ShippingStatus.PACKED);

        shipping = shippingRepository.save(shipping);

        return mapToResponse(shipping);
    }

    @Override
    public ShippingResponse updateStatus(Long shippingId, String status) {

        Shipping shipping = shippingRepository.findById(shippingId)
                .orElseThrow(() -> new RuntimeException("Shipping not found"));

        shipping.setStatus(ShippingStatus.valueOf(status));

        if (status.equals("SHIPPED")) {
            shipping.setShippedDate(LocalDateTime.now());
        }

        if (status.equals("DELIVERED")) {
            shipping.setDeliveredDate(LocalDateTime.now());
        }

        shipping = shippingRepository.save(shipping);
        return mapToResponse(shipping);
    }

    @Override
    public ShippingResponse getShippingByOrder(Long orderId) {
        Shipping shipping = shippingRepository.findByOrderId(orderId);
        return mapToResponse(shipping);
    }


    private ShippingResponse mapToResponse(Shipping shipping) {

        ShippingResponse response = new ShippingResponse();
        response.setShippingId(shipping.getId());
        response.setOrderId(shipping.getOrder().getId());
        response.setTrackingNumber(shipping.getTrackingNumber());
        response.setCourierName(shipping.getCourierName());
        response.setStatus(shipping.getStatus());

        return response;
    }
}
