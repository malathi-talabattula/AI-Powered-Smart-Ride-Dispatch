package com.smartride.service;

import com.smartride.entity.Customer;
import com.smartride.entity.Driver;
import com.smartride.entity.Ride;
import com.smartride.repository.RideRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DistanceService distanceService;

    @Autowired
    private FareService fareService;

    @Autowired
    private DriverAssignmentService
            driverAssignmentService;

    public Ride bookRide(
            Customer customer,
            String pickup,
            String destination) {

        double distance =
                distanceService
                        .calculateDistance(
                                pickup,
                                destination);

        double fare =
                fareService
                        .calculateFare(
                                distance);

        Driver driver =
                driverAssignmentService
                        .assignDriver();

        if(driver == null) {
            return null;
        }

        Ride ride = new Ride();

        ride.setCustomer(customer);

        ride.setDriver(driver);

        ride.setPickup(pickup);

        ride.setDestination(destination);

        ride.setDistance(distance);

        ride.setFare(fare);

        ride.setStatus("REQUESTED");

        ride.setRideDate(
                LocalDateTime.now());

        return rideRepository.save(ride);
    }
}