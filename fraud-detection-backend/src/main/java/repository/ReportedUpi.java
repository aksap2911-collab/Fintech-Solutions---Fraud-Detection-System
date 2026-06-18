package com.finshield.fraud.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reported_upi")
public class ReportedUpi {
    @Id
    private String upiId;
    private int reportCount;
    private double scamScore;

    // ALL GETTERS & SETTERS
    public String getUpiId() { return upiId; }
    public void setUpiId(String upiId) { this.upiId = upiId; }

    public int getReportCount() { return reportCount; }
    public void setReportCount(int reportCount) { this.reportCount = reportCount; }

    public double getScamScore() { return scamScore; }
    public void setScamScore(double scamScore) { this.scamScore = scamScore; }
}
