package com.ecom.E_Commerce.Backend.controller;

import com.ecom.E_Commerce.Backend.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentWebhookController {

    private final PaymentService paymentService;

    public PaymentWebhookController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/webhook")
    public String paymentWebhook(@RequestBody Map<String, Object> payload) {
        paymentService.updatePaymentStatus(payload);
        return "Webhook Received";
    }
}
