package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.entity.Order;

public interface EmailService {
    void sendInvoiceEmail(String to, Order order);

    void sendEmail(String to, String subject, String text);
}
