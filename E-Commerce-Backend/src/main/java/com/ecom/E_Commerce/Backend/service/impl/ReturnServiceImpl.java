package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.ReturnRequestDto;
import com.ecom.E_Commerce.Backend.dto.ReturnResponseDto;
import com.ecom.E_Commerce.Backend.entity.*;
import com.ecom.E_Commerce.Backend.repository.*;
import com.ecom.E_Commerce.Backend.service.ReturnService;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReturnServiceImpl implements ReturnService {

    @Value("${razorpay.keyId}")
    private String razorKey;

    @Value("${razorpay.secretKey}")
    private String razorSecret;

    private final ReturnRequestRepository returnRepo;
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final PaymentRepository paymentRepo;

    public ReturnServiceImpl(ReturnRequestRepository returnRepo,
                             OrderRepository orderRepo,
                             UserRepository userRepo,
                             PaymentRepository paymentRepo) {
        this.returnRepo = returnRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.paymentRepo = paymentRepo;
    }

    @Override
    public ReturnResponseDto applyReturn(ReturnRequestDto dto) {
        Order order = orderRepo.findById(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Basic business rule: only allow returns for orders in DELIVERED or CONFIRMED state
        if (!"DELIVERED".equalsIgnoreCase(order.getStatus()) && !"CONFIRMED".equalsIgnoreCase(order.getStatus())) {
            throw new RuntimeException("Return not allowed for order status: " + order.getStatus());
        }

        ReturnRequest rr = new ReturnRequest();
        rr.setOrder(order);
        rr.setUser(user);
        rr.setAmount(dto.getAmount() != null ? dto.getAmount() : order.getTotalAmount());
        rr.setReason(dto.getReason());
        rr.setStatus(ReturnStatus.PENDING);
        rr.setRequestedAt(LocalDateTime.now());

        return mapToDto(returnRepo.save(rr));
    }

    @Override
    public ReturnResponseDto updateStatus(Long returnId, ReturnStatus status, String adminNote) throws Exception {
        ReturnRequest rr = returnRepo.findById(returnId)
                .orElseThrow(() -> new RuntimeException("Return request not found"));

        rr.setStatus(status);
        rr.setAdminNote(adminNote);
        rr.setUpdatedAt(LocalDateTime.now());

        // If admin approves and marks REFUNDED, perform refund via Razorpay
        if (status == ReturnStatus.REFUNDED) {
            // find payment for the order (you should store payment.paymentId when completing payment)
            Payment payment = paymentRepo.findByOrder(rr.getOrder());
            if (payment == null || payment.getRazorpayPaymentId() == null) {
                throw new RuntimeException("Payment not found or not completed for order: " + rr.getOrder().getId());
            }

            // Call Razorpay refund
            processRefund(payment.getRazorpayPaymentId(), rr.getAmount());

            // update payment and order statuses
            payment.setStatus("REFUNDED");
            payment.setRazorpayPaymentId(payment.getRazorpayPaymentId());
            paymentRepo.save(payment);

            rr.getOrder().setStatus("REFUNDED");
            orderRepo.save(rr.getOrder());
        }

        return mapToDto(returnRepo.save(rr));
    }

    @Override
    public List<ReturnResponseDto> getReturnsByUser(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return returnRepo.findByUser(user).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public List<ReturnResponseDto> getAllReturns() {
        return returnRepo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    // --- helpers ---
    private ReturnResponseDto mapToDto(ReturnRequest rr) {
        ReturnResponseDto dto = new ReturnResponseDto();
        dto.setId(rr.getId());
        dto.setOrderId(rr.getOrder().getId());
        dto.setUserId(rr.getUser().getId());
        dto.setAmount(rr.getAmount());
        dto.setReason(rr.getReason());
        dto.setStatus(rr.getStatus());
        dto.setAdminNote(rr.getAdminNote());
        dto.setRequestedAt(rr.getRequestedAt());
        dto.setUpdatedAt(rr.getUpdatedAt());
        return dto;
    }

    private void processRefund(String razorpayPaymentId, Double amount) throws Exception {
        int amountPaise = (int) Math.round(amount * 100);

        RazorpayClient client = new RazorpayClient(razorKey, razorSecret);

        JSONObject request = new JSONObject();
        request.put("amount", amountPaise);

        client.payments.refund(razorpayPaymentId, request);
    }

}
