package com.example.receiver.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


//Задание 6.1
@Component
public class StatsListener {

    private int count = 0;

    @KafkaListener(topics = "orders", groupId = "stats")
    public void onMessage(String message) {
        count++;
        System.out.println("Всего заказов: " + count);
    }
}