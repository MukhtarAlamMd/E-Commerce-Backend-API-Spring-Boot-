package com.ecom.E_Commerce.Backend.dto;

import com.ecom.E_Commerce.Backend.enums.ShippingStatus;
import lombok.Data;

@Data
public class ShippingResponse {

    private Long shippingId;
    private Long orderId;
    private String trackingNumber;
    private ShippingStatus status;
    private String courierName;
}
