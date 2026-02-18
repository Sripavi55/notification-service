package com.kce.shopverse.notification.service;

import org.springframework.data.domain.Page;
import com.kce.shopverse.notification.model.Notification;

public interface NotificationService {

    Notification createNotification(Notification notification);

    Page<Notification> getUserNotifications(String email, int page, int size);

    Notification markAsRead(String id);

    void deleteNotification(String id);
}
