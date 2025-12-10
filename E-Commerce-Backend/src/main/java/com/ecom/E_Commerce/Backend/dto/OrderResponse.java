package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class OrderResponse {

    private Long orderId;
    private String productName;
    private String userName;
    private Double amount;
    private String status;
}
