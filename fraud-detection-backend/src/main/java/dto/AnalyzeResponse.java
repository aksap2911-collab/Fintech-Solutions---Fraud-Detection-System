package com.finshield.fraud.dto;

import java.util.List;

public class AnalyzeResponse {
    public double riskScore;
    public String riskLevel;
    public List<String> reasons;
    public String recommendedAction;
}
