package com.ai.platform.backend.dto;

import com.ai.platform.backend.model.RiskLevel;

public class DetectionResponse {
    private RiskLevel riskLevel;
    private double fraudProbability;
    private String recommendations;

    public DetectionResponse(RiskLevel riskLevel, double fraudProbability, String recommendations) {
        this.riskLevel = riskLevel;
        this.fraudProbability = fraudProbability;
        this.recommendations = recommendations;
    }

    // Getters and setters
    public RiskLevel getRiskLevel() { return riskLevel; }
    public void setRiskLevel(RiskLevel riskLevel) { this.riskLevel = riskLevel; }
    public double getFraudProbability() { return fraudProbability; }
    public void setFraudProbability(double fraudProbability) { this.fraudProbability = fraudProbability; }
    public String getRecommendations() { return recommendations; }
    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }
}
