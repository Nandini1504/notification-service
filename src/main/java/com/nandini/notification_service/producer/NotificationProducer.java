package com.nandini.notification_service.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "notifications";

    public void sendNotification(Long userId, String type, String message) {
        String payload = userId + "::" + type + "::" + message;
        kafkaTemplate.send(TOPIC, payload);
        log.info("Sent notification to Kafka: {}", payload);
    }
}