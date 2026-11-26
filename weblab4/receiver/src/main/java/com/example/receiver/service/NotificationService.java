package com.example.receiver.service;

import com.example.receiver.entity.Notification;
import com.example.receiver.repository.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public void process(String message) {
        // Имитация медленной работы (например, отправки письма)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Notification notification = new Notification();
        notification.setMessage(message);
        repository.save(notification);
    }
}