package com.nandini.notification_service.controller;

import com.nandini.notification_service.entity.User;
import com.nandini.notification_service.producer.NotificationProducer;
import com.nandini.notification_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final NotificationProducer notificationProducer;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userRepository.save(user));
    }

    @PostMapping("/{userId}/notify")
    public ResponseEntity<String> sendNotification(
            @PathVariable Long userId,
            @RequestParam String type,
            @RequestParam String message) {
        notificationProducer.sendNotification(userId, type, message);
        return ResponseEntity.ok("Notification sent to Kafka!");
    }
}