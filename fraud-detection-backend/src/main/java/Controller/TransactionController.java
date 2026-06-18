package com.finshield.fraud.controller;

import com.finshield.fraud.dto.AnalyzeRequest;
import com.finshield.fraud.dto.AnalyzeResponse;
import com.finshield.fraud.service.RiskScoringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private RiskScoringService riskScoringService;

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(@RequestBody AnalyzeRequest request) {
        return riskScoringService.analyzeTransaction(request);
    }
}
