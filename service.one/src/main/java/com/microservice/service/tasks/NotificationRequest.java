package com.microservice.service.tasks;

public record NotificationRequest(
        String message,
        String email
) {
}
