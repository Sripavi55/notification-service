package com.kce.shopverse.notification.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.kce.shopverse.notification.model.Notification;

public interface NotificationRepository extends MongoRepository<Notification, String> {

    Page<Notification> findByUserEmail(String userEmail, Pageable pageable);
}
