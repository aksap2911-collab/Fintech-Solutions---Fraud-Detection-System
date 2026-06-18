package com.finshield.fraud.service;

import com.finshield.fraud.dto.AnalyzeRequest;
import com.finshield.fraud.dto.AnalyzeResponse;
import com.finshield.fraud.entity.ReportedUpi;
import com.finshield.fraud.entity.Transaction;
import com.finshield.fraud.entity.UserStats;
import com.finshield.fraud.repository.ReportedUpiRepository;
import com.finshield.fraud.repository.TransactionRepository;
import com.finshield.fraud.repository.UserStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RiskScoringService {

    @Autowired
    private UserStatsRepository userStatsRepository;

    @Autowired
    private ReportedUpiRepository reportedUpiRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public AnalyzeResponse analyzeTransaction(AnalyzeRequest request) {
        AnalyzeResponse response = new AnalyzeResponse();
        List<String> reasons = new ArrayList<>();
        double score = 0.0;

        // Get user stats
        Optional<UserStats> userStatsOpt = userStatsRepository.findById(request.userId);
        UserStats stats = userStatsOpt.orElseGet(UserStats::new);

        // Agent 1: Amount anomaly
        double zScore = (request.amount - stats.getAvgAmount()) / stats.getStdAmount();
        if (zScore > 2.0) {
            score += 25;
            reasons.add("Amount much higher than usual");
        }

        // Agent 2: Location check
        if (!request.location.equalsIgnoreCase(stats.getUsualCity())) {
            score += 20;
            reasons.add("Unusual location");
        }

        // Agent 3: Time check
        LocalTime now = LocalTime.now();
        if (now.getHour() < stats.getUsualHourStart() || now.getHour() > stats.getUsualHourEnd()) {
            score += 15;
            reasons.add("Unusual time of day");
        }

        // Agent 4: UPI scam check
        Optional<ReportedUpi> reportedOpt = reportedUpiRepository.findById(request.upiId);
        if (reportedOpt.isPresent()) {
            double scamScore = reportedOpt.get().getScamScore();
            score += scamScore * 10;
            reasons.add("Receiver has scam reports");
        }

        // Agent 5: Device fingerprint
        if (request.deviceId.startsWith("NEW") || request.deviceId.contains("UNKNOWN")) {
            score += 25;
            reasons.add("New/unknown device");
        }

        // Cap score at 100
        score = Math.min(100, score);

        response.riskScore = score;
        response.riskLevel = getRiskLevel(score);
        response.reasons = reasons;
        response.recommendedAction = getRecommendedAction(score);

        // Save transaction
        Transaction transaction = new Transaction();
        transaction.setUserId(request.userId);
        transaction.setAmount(request.amount);
        transaction.setLocation(request.location);
        transaction.setUpiId(request.upiId);
        transaction.setDeviceId(request.deviceId);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setRiskScore(score);
        transaction.setRiskLevel(response.riskLevel);
        transaction.setReasons(String.join(", ", reasons));
        transactionRepository.save(transaction);

        return response;
    }

    private String getRiskLevel(double score) {
        if (score < 30) return "LOW";
        if (score < 70) return "MEDIUM";
        return "HIGH";
    }

    private String getRecommendedAction(double score) {
        if (score < 30) return "ALLOW";
        if (score < 70) return "REQUIRE_OTP";
        return "BLOCK_AND_ALERT";
    }
}
