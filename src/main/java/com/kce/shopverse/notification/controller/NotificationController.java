package com.kce.shopverse.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.kce.shopverse.notification.model.Notification;
import com.kce.shopverse.notification.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationService service;

    // Create Notification
    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        return service.createNotification(notification);
    }

    // Get with Pagination + Sorting
    @GetMapping("/{email}")
    public Page<Notification> getByUser(
            @PathVariable String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return service.getUserNotifications(email, page, size);
    }

    // Mark As Read
    @PutMapping("/read/{id}")
    public Notification markRead(@PathVariable String id) {
        return service.markAsRead(id);
    }

    // Delete Notification
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.deleteNotification(id);
        return "Notification deleted successfully";
    }
}
