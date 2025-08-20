package com.ai.platform.backend.service.impl;

import com.ai.platform.backend.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendSmsNotification(String phoneNumber, String message) {
        // For now, just print to console
        System.out.println("SMS to " + phoneNumber + ": " + message);
    }

    @Override
    public void sendEmailNotification(String email, String subject, String message) {
        // For now, just print to console
        System.out.println("Email to " + email + " | Subject: " + subject + " | Message: " + message);
    }
}
