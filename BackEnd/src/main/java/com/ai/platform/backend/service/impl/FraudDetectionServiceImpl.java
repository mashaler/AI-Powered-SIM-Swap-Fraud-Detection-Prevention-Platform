package com.ai.platform.backend.service.impl;

import com.ai.platform.backend.ai.FraudDetectionModel;
import com.ai.platform.backend.dto.DetectionRequest;
import com.ai.platform.backend.dto.DetectionResponse;
import com.ai.platform.backend.model.*;
import com.ai.platform.backend.repository.FraudAttemptRepository;
import com.ai.platform.backend.repository.TransactionRepository;
import com.ai.platform.backend.service.UserService;
import com.ai.platform.backend.service.CarrierService;
import com.ai.platform.backend.service.FraudDetectionService;
import com.ai.platform.backend.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FraudDetectionServiceImpl implements FraudDetectionService {

    @Autowired
    private FraudDetectionModel fraudDetectionModel;

    @Autowired
    private CarrierService carrierService;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private FraudAttemptRepository fraudAttemptRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private NotificationService notificationService;

    @Override
    public DetectionResponse analyzeTransaction(DetectionRequest request, String username) {
        User user = userService.findByUsername(username);
        
        // Extract features and get carrier data
        CarrierData carrierData = carrierService.getCarrierData(request.getPhoneNumber());
        boolean recentSimSwap = carrierService.checkRecentSimSwap(request.getPhoneNumber());
        
        // Apply AI model to detect fraud
        double fraudProbability = fraudDetectionModel.predict(request, carrierData, recentSimSwap);
        
        // Determine risk level
        RiskLevel riskLevel = determineRiskLevel(fraudProbability);
        
        // Save transaction
        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setPhoneNumber(request.getPhoneNumber());
        transaction.setAmount(request.getAmount());
        transaction.setRecipient(request.getRecipient());
        transaction.setLocation(request.getLocation());
        transaction.setTransactionType(request.getTransactionType());
        transaction.setRiskLevel(riskLevel.toString());
        transaction.setFraudProbability(fraudProbability);
        transaction.setCreatedAt(LocalDateTime.now());
        transaction = transactionRepository.save(transaction);
        
        // Log fraud attempt if high risk
        if (riskLevel == RiskLevel.HIGH) {
            String reason = "High fraud probability detected: " + String.format("%.2f", fraudProbability * 100) + "%";
            logFraudAttempt(transaction.getId(), reason, "Transaction flagged for review");
            
            // Send notification
            notificationService.sendSmsNotification(user.getPhoneNumber(), 
                "Suspicious transaction detected. Please contact support.");
        }
        
        return new DetectionResponse(riskLevel, fraudProbability, generateRecommendations(riskLevel));
    }

    @Override
    public List<DetectionResponse> getDetectionHistory(String username) {
        User user = userService.findByUsername(username);
        List<Transaction> transactions = transactionRepository.findByUserOrderByCreatedAtDesc(user);
        
        return transactions.stream().map(t -> 
            new DetectionResponse(
                RiskLevel.valueOf(t.getRiskLevel()), 
                t.getFraudProbability(), 
                generateRecommendations(RiskLevel.valueOf(t.getRiskLevel()))
            )
        ).collect(Collectors.toList());
    }

    @Override
    public List<FraudAttempt> getAllFraudAttempts() {
        return fraudAttemptRepository.findAllByOrderByDetectedAtDesc();
    }

    @Override
    public void logFraudAttempt(Long transactionId, String reason, String actionTaken) {
        FraudAttempt fraudAttempt = new FraudAttempt();
        fraudAttempt.setTransactionId(transactionId);
        fraudAttempt.setReason(reason);
        fraudAttempt.setActionTaken(actionTaken);
        fraudAttempt.setDetectedAt(LocalDateTime.now());
        fraudAttemptRepository.save(fraudAttempt);
    }

    private RiskLevel determineRiskLevel(double probability) {
        if (probability > 0.8) return RiskLevel.HIGH;
        if (probability > 0.5) return RiskLevel.MEDIUM;
        return RiskLevel.LOW;
    }

    private String generateRecommendations(RiskLevel riskLevel) {
        switch (riskLevel) {
            case HIGH:
                return "Immediate action required. Block transaction and contact customer.";
            case MEDIUM:
                return "Additional verification needed. Request second factor authentication.";
            case LOW:
                return "Proceed with standard security protocols.";
            default:
                return "No specific recommendations.";
        }
    }
}