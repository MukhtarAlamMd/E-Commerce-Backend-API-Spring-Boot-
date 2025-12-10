package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.PaymentRequest;
import com.ecom.E_Commerce.Backend.dto.PaymentResponse;

import java.util.Map;

public interface PaymentService {

    PaymentResponse createPayment(PaymentRequest request) throws Exception;

    void updatePaymentStatus(Map<String, Object> webhookData);
}
