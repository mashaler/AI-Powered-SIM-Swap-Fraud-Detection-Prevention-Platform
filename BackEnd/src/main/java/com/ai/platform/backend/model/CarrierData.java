package com.ai.platform.backend.model;

import java.time.LocalDateTime;

public class CarrierData {
    private String phoneNumber;
    private String carrier;
    private int accountAgeDays;
    private LocalDateTime lastSimChangeDate;

    // Getters and setters
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }
    public int getAccountAgeDays() { return accountAgeDays; }
    public void setAccountAgeDays(int accountAgeDays) { this.accountAgeDays = accountAgeDays; }
    public LocalDateTime getLastSimChangeDate() { return lastSimChangeDate; }
    public void setLastSimChangeDate(LocalDateTime lastSimChangeDate) { this.lastSimChangeDate = lastSimChangeDate; }
}