package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.entity.Notification;
import java.util.List;

public interface NotificationService {

    void sendNotification(Long userId, String email, String message);

    List<Notification> getNotifications(Long userId);

    void markAsRead(Long id);
}
