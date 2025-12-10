package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.PaymentRequest;
import com.ecom.E_Commerce.Backend.dto.PaymentResponse;
import com.ecom.E_Commerce.Backend.entity.Order;
import com.ecom.E_Commerce.Backend.entity.Payment;
import com.ecom.E_Commerce.Backend.repository.OrderRepository;
import com.ecom.E_Commerce.Backend.repository.PaymentRepository;
import com.ecom.E_Commerce.Backend.service.PaymentService;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    @Value("${razorpay.keyId}")
    private String razorKey;

    @Value("${razorpay.secretKey}")
    private String razorSecret;
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public PaymentResponse createPayment(PaymentRequest request) throws Exception {

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        RazorpayClient razorpay = new RazorpayClient(razorKey, razorSecret);

        JSONObject options = new JSONObject();
        options.put("amount", request.getAmount() * 100);
        options.put("currency", "INR");
        options.put("receipt", "order_" + order.getId());

        com.razorpay.Order razorOrder = razorpay.orders.create(options);

        Payment payment = new Payment();
        payment.setRazorpayOrderId(razorOrder.get("id"));
        payment.setAmount(request.getAmount());
        payment.setOrder(order);
        payment.setStatus("CREATED");

        paymentRepository.save(payment);

        return new PaymentResponse(
                razorOrder.get("id"),
                "https://rzp.io/i/" + razorOrder.get("id"),
                request.getAmount()
        );
    }

    @Override
    public void updatePaymentStatus(Map<String, Object> data) {

        String razorpayOrderId = (String) data.get("razorpay_order_id");
        String razorpayPaymentId = (String) data.get("razorpay_payment_id");
        String status = (String) data.get("status");

        Payment payment = paymentRepository.findByRazorpayOrderId(razorpayOrderId)
                .orElseThrow(() -> new RuntimeException("Payment not found!"));

        payment.setRazorpayPaymentId(razorpayPaymentId);
        payment.setStatus(status);

        paymentRepository.save(payment);

        Order order = payment.getOrder();

        if ("SUCCESS".equalsIgnoreCase(status)) {
            order.setStatus("PAID");
        } else {
            order.setStatus("FAILED");
        }

        orderRepository.save(order);
    }

}
