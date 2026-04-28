package com.boldtech.logistics.controller;

import com.boldtech.logistics.entity.Notification;
import com.boldtech.logistics.repository.NotificationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private final NotificationRepository notifications;

    public NotificationController(NotificationRepository notifications) {
        this.notifications = notifications;
    }

    @GetMapping
    public List<Notification> findAll() {
        return notifications.findAll();
    }

    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        return notifications.save(notification);
    }
}
