package com.ai.platform.backend.ai;

import com.ai.platform.backend.dto.DetectionRequest;
import com.ai.platform.backend.model.CarrierData;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class FeatureExtractor {
    
    public Map<String, Object> extractFeatures(DetectionRequest request, CarrierData carrierData, boolean recentSimSwap) {
        Map<String, Object> features = new HashMap<>();
        
        // Transaction features
        features.put("amount", request.getAmount());
        features.put("transaction_type", request.getTransactionType());
        
        // Account features
        features.put("account_age_days", carrierData.getAccountAgeDays());
        features.put("recent_sim_swap", recentSimSwap ? 1 : 0);
        
        // Location features (simplified)
        features.put("location_risk", calculateLocationRisk(request.getLocation()));
        
        return features;
    }
    
    private double calculateLocationRisk(String location) {
        // Simplified location risk calculation
        // In a real implementation, this would use geolocation data
        if (location == null || location.isEmpty()) return 0.3;
        if (location.toLowerCase().contains("unknown")) return 0.7;
        return 0.1;
    }
}
