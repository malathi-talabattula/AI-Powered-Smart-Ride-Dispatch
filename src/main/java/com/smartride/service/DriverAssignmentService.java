package com.smartride.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartride.entity.Driver;
import com.smartride.repository.DriverRepository;
import com.smartride.repository.RideRepository;

@Service
public class DriverAssignmentService {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private RideRepository rideRepository;

    public Driver assignDriver() {

        List<Driver> drivers =
                driverRepository.findByAvailableTrue();

        for (Driver driver : drivers) {

            long activeRides =
                    rideRepository.countByDriverAndStatus(
                            driver,
                            "ACTIVE");

            if (activeRides == 0) {
                return driver;
            }
        }

        return null;
    }
}