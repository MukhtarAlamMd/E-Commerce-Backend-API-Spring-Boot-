package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.ShippingRequest;
import com.ecom.E_Commerce.Backend.dto.ShippingResponse;

public interface ShippingService {

    ShippingResponse createShipping(ShippingRequest request);

    ShippingResponse updateStatus(Long shippingId, String status);

    ShippingResponse getShippingByOrder(Long orderId);
}
