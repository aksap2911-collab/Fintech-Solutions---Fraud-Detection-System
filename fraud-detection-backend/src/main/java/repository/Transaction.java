package com.finshield.fraud.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private double amount;
    private String location;
    private String upiId;
    private String deviceId;
    private LocalDateTime timestamp;
    private double riskScore;  // Keep double as you have
    private String riskLevel;
    private String reasons;
    private String status;     // ADDED - dashboard needs this

    // DEFAULT CONSTRUCTOR
    public Transaction() {}

    // FULL CONSTRUCTOR FOR EASY DATA LOAD
    public Transaction(String userId, double amount, String upiId, String location,
                       String deviceId, LocalDateTime timestamp, double riskScore,
                       String riskLevel, String status) {
        this.userId = userId;
        this.amount = amount;
        this.upiId = upiId;
        this.location = location;
        this.deviceId = deviceId;
        this.timestamp = timestamp;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
        this.status = status;
        this.reasons = "AI Agent Analysis";
    }

    // ALL GETTERS & SETTERS (COPY YOURS + status)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getUpiId() { return upiId; }
    public void setUpiId(String upiId) { this.upiId = upiId; }
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public double getRiskScore() { return riskScore; }
    public void setRiskScore(double riskScore) { this.riskScore = riskScore; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public String getReasons() { return reasons; }
    public void setReasons(String reasons) { this.reasons = reasons; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
