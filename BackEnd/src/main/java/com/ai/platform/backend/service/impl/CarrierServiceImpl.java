package com.ai.platform.backend.service.impl;

import com.ai.platform.backend.model.CarrierData;
import com.ai.platform.backend.service.CarrierService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class CarrierServiceImpl implements CarrierService {

    // In a real implementation, this would integrate with carrier APIs
    // This is a mock implementation for demonstration
    
    @Override
    public CarrierData getCarrierData(String phoneNumber) {
        // Mock implementation - in real app, this would call carrier APIs
        CarrierData data = new CarrierData();
        data.setPhoneNumber(phoneNumber);
        data.setCarrier(determineCarrier(phoneNumber));
        data.setAccountAgeDays(new Random().nextInt(365 * 3)); // 0-3 years
        data.setLastSimChangeDate(LocalDateTime.now().minusDays(new Random().nextInt(30)));
        return data;
    }

    @Override
    public boolean checkRecentSimSwap(String phoneNumber) {
        // Mock implementation - 5% chance of recent SIM swap
        return new Random().nextDouble() < 0.05;
    }

    private String determineCarrier(String phoneNumber) {
        // Simple mock based on phone number prefix
        if (phoneNumber.startsWith("123")) return "Verizon";
        if (phoneNumber.startsWith("456")) return "AT&T";
        if (phoneNumber.startsWith("789")) return "T-Mobile";
        return "Unknown Carrier";
    }
}