package com.smartride.service;

import org.springframework.stereotype.Service;

@Service
public class FareService {

    public double calculateFare(double distance) {

        double baseFare = 50;

        double perKmRate = 12;

        double surgeMultiplier = 1.5;

        return (baseFare + (distance * perKmRate))
                * surgeMultiplier;
    }
}