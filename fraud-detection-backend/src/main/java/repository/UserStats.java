package com.finshield.fraud.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_stats")
public class UserStats {
    @Id
    private String userId;
    private double avgAmount;
    private double stdAmount;
    private String usualCity;
    private int usualHourStart;
    private int usualHourEnd;

    // ALL GETTERS & SETTERS
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public double getAvgAmount() { return avgAmount; }
    public void setAvgAmount(double avgAmount) { this.avgAmount = avgAmount; }

    public double getStdAmount() { return stdAmount; }
    public void setStdAmount(double stdAmount) { this.stdAmount = stdAmount; }

    public String getUsualCity() { return usualCity; }
    public void setUsualCity(String usualCity) { this.usualCity = usualCity; }

    public int getUsualHourStart() { return usualHourStart; }
    public void setUsualHourStart(int usualHourStart) { this.usualHourStart = usualHourStart; }

    public int getUsualHourEnd() { return usualHourEnd; }
    public void setUsualHourEnd(int usualHourEnd) { this.usualHourEnd = usualHourEnd; }
}
