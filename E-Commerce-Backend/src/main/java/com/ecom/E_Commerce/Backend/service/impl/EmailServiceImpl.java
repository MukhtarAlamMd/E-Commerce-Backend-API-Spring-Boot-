package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.entity.Order;
import com.ecom.E_Commerce.Backend.service.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendInvoiceEmail(String to, Order order) {
        String subject = "Order Confirmation - #" + order.getId();
        String body = "Dear Customer, \n\n"
                + "Thank you for shopping with us.\n"
                + "Your order #" + order.getId() + " is confirmed.\n"
                + "Amount Paid: " + order.getTotalAmount() + "\n\n"
                + "Best Regards,\n"
                + "E-Commerce Team";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }

    @Override
    public void sendEmail(String to, String subject, String text) {

    }
}
