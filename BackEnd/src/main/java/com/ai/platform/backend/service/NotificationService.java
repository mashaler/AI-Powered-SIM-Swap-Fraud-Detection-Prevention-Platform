package com.ai.platform.backend.service;

public interface NotificationService {
    void sendSmsNotification(String phoneNumber, String message);
    void sendEmailNotification(String email, String subject, String message);
}