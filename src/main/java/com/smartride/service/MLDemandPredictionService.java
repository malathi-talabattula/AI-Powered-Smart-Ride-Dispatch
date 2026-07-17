package com.smartride.service;

import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class MLDemandPredictionService {

    public String predictDemand() {

        int hour = LocalTime.now().getHour();

        if ((hour >= 8 && hour <= 10)
                || (hour >= 17 && hour <= 20)) {
            return "HIGH";
        }

        if (hour >= 11 && hour <= 16) {
            return "MEDIUM";
        }

        return "LOW";
    }
}