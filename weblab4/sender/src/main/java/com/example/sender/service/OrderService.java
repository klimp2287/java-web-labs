package com.example.sender.service;

import com.example.sender.dto.OrderRequest;
import com.example.sender.dto.OrderResponse;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // Задание 6.2
    public OrderResponse createOrder(OrderRequest request) {
        String text = "Заказ: " + request.product()
                + ", количество: " + request.quantity();

        kafkaTemplate.send("orders", request.product(), text);
        System.out.println("Отправлено в Kafka: " + text);

        return new OrderResponse("Заказ принят", text);
    }
}