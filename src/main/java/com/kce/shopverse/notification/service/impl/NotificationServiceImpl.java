package com.kce.shopverse.notification.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.kce.shopverse.notification.model.Notification;
import com.kce.shopverse.notification.repository.NotificationRepository;
import com.kce.shopverse.notification.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository repository;

    @Override
    public Notification createNotification(Notification notification) {
        return repository.save(notification);
    }

    @Override
    public Page<Notification> getUserNotifications(String email, int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        return repository.findByUserEmail(email, pageable);
    }

    @Override
    public Notification markAsRead(String id) {

        Notification notification = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setRead(true);
        return repository.save(notification);
    }

    @Override
    public void deleteNotification(String id) {
        repository.deleteById(id);
    }
}
