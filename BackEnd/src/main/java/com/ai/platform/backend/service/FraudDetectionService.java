package com.ai.platform.backend.service;

import com.ai.platform.backend.dto.DetectionRequest;
import com.ai.platform.backend.dto.DetectionResponse;
import com.ai.platform.backend.model.FraudAttempt;

import java.util.List;

public interface FraudDetectionService {
    DetectionResponse analyzeTransaction(DetectionRequest request, String username);
    List<DetectionResponse> getDetectionHistory(String username);
    List<FraudAttempt> getAllFraudAttempts();
    void logFraudAttempt(Long transactionId, String reason, String actionTaken);
}