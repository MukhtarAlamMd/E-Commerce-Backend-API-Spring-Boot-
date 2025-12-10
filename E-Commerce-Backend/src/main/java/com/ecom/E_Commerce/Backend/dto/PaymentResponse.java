package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;
@Data
public class PaymentResponse {

    private String razorpayOrderId;
    private String paymentUrl;
    private Double amount;

    public PaymentResponse(String razorpayOrderId, String paymentUrl, Double amount) {
        this.razorpayOrderId = razorpayOrderId;
        this.paymentUrl = paymentUrl;
        this.amount = amount;
    }

}
