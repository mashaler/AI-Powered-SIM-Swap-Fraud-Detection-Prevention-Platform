package com.ai.platform.backend.ai;

import com.ai.platform.backend.dto.DetectionRequest;
import com.ai.platform.backend.model.CarrierData;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class FraudDetectionModel {
    
    // In a real implementation, this would use a trained machine learning model
    // This is a simplified version for demonstration
    
    public double predict(DetectionRequest request, CarrierData carrierData, boolean recentSimSwap) {
        // Base fraud probability
        double fraudProbability = 0.05; // 5% base probability
        
        // Adjust based on transaction amount (higher amount = higher risk)
        fraudProbability += Math.min(request.getAmount() / 10000.0, 0.3);
        
        // Adjust based on account age (newer accounts = higher risk)
        fraudProbability += (1 - Math.min(carrierData.getAccountAgeDays() / 365.0, 1)) * 0.2;
        
        // If recent SIM swap, significantly increase risk
        if (recentSimSwap) {
            fraudProbability += 0.4;
        }
        
        // Add some randomness for demonstration
        fraudProbability += (new Random().nextDouble() - 0.5) * 0.1;
        
        // Ensure probability is between 0 and 1
        return Math.max(0, Math.min(1, fraudProbability));
    }
}
