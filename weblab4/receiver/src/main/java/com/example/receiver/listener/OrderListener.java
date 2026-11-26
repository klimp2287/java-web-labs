package com.example.receiver.listener;

import com.example.receiver.service.NotificationService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderListener {

    private final NotificationService service;

    public OrderListener(NotificationService service) {
        this.service = service;
    }

    // Задание 6.2
    @KafkaListener(topics = "orders")
    public void onMessage(ConsumerRecord<String, String> record) {
        System.out.println("Получено сообщение: " + record.value()
                + " (ключ=" + record.key()
                + ", раздел=" + record.partition() + ")");
        service.process(record.value());
        System.out.println("Уведомление сохранено");
    }
}