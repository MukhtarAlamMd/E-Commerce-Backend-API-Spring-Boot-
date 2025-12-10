package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.entity.Notification;
import com.ecom.E_Commerce.Backend.repository.NotificationRepository;
import com.ecom.E_Commerce.Backend.service.EmailService;
import com.ecom.E_Commerce.Backend.service.NotificationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailService emailService;

    public NotificationServiceImpl(NotificationRepository notificationRepository, EmailService emailService) {
        this.notificationRepository = notificationRepository;
        this.emailService = emailService;
    }

    @Override
    public void sendNotification(Long userId, String email, String message) {

        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setEmail(email);
        notification.setMessage(message);

        notificationRepository.save(notification);

        // Send Email
        emailService.sendEmail(email, "E-Commerce Notification", message);
    }

    @Override
    public List<Notification> getNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @Override
    public void markAsRead(Long id) {
        Notification noti = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        noti.setReadFlag(true);
        notificationRepository.save(noti);
    }
}
