package com.nandini.notification_service.consumer;

import com.nandini.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "notifications", groupId = "notification-group")
    public void consume(String message) {
        log.info("Consumed message from Kafka: {}", message);
        String[] parts = message.split("::");
        if (parts.length == 3) {
            Long userId = Long.parseLong(parts[0]);
            String type = parts[1];
            String content = parts[2];
            notificationService.createNotification(userId, type, content);
        }
    }
}