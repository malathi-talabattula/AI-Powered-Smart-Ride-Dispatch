package com.smartride.service;

import org.springframework.stereotype.Service;

@Service
public class MLFarePredictionService {

    public double predictFare(
            double distance,
            int trafficLevel,
            int demandLevel) {

        return (distance * 15)
                + (trafficLevel * 20)
                + (demandLevel * 15);
    }
}