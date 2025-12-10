package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class ShippingRequest {

    private Long orderId;
    private String courierName;
}
