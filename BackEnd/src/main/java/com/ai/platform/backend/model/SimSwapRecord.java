package com.ai.platform.backend.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sim_swap_records")
public class SimSwapRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String phoneNumber;

    @Column(nullable = false)
    private String carrier;

    @Column(nullable = false)
    private LocalDateTime swapDate;

    private String previousImei;

    @Column(nullable = false)
    private String newImei;

    @Column(nullable = false)
    private String status;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }
    public LocalDateTime getSwapDate() { return swapDate; }
    public void setSwapDate(LocalDateTime swapDate) { this.swapDate = swapDate; }
    public String getPreviousImei() { return previousImei; }
    public void setPreviousImei(String previousImei) { this.previousImei = previousImei; }
    public String getNewImei() { return newImei; }
    public void setNewImei(String newImei) { this.newImei = newImei; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
