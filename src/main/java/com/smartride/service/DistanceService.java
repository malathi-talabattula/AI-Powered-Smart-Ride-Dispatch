package com.smartride.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class DistanceService {

    private final Map<String, Double> routeDistances =
            new HashMap<>();

    public DistanceService() {

        routeDistances.put(
                "Srikakulam-Vizianagaram",
                60.0);

        routeDistances.put(
                "Vizianagaram-Visakhapatnam",
                55.0);

        routeDistances.put(
                "Srikakulam-Visakhapatnam",
                110.0);

        routeDistances.put(
                "Srikakulam-Tekkali",
                40.0);
    }

    public double calculateDistance(
            String pickup,
            String destination) {

        String key =
                pickup + "-" + destination;

         return Math.round((5 + Math.random() * 45) * 10.0) / 10.0;
    }
}