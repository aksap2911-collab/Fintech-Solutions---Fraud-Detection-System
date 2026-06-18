package com.finshield.fraud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/")
    public String home() {
        return """
            🚀 FinShield Fraud Detection Backend Active!
            
            POST /api/analyze with:
            {
              "userId": "U123",
              "amount": 15000,
              "location": "Delhi", 
              "upiId": "scam@paytm",
              "deviceId": "NEWDEVICE"
            }
            
            H2 Console: http://localhost:8080/h2-console
            """;
    }
}
