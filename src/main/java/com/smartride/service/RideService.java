package com.smartride.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartride.entity.Customer;
import com.smartride.entity.Driver;
import com.smartride.entity.Ride;
import com.smartride.repository.RideRepository;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DistanceService distanceService;

   @Autowired
private MLFarePredictionService farePredictionService;
@Autowired
private MLDemandPredictionService demandPredictionService;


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

       String demand =
        demandPredictionService.predictDemand();

int demandLevel;

if(demand.equals("HIGH")) {
    demandLevel = 3;
}
else if(demand.equals("MEDIUM")) {
    demandLevel = 2;
}
else {
    demandLevel = 1;
}

int trafficLevel = 2;

double fare =
        farePredictionService.predictFare(
                distance,
                trafficLevel,
                demandLevel);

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