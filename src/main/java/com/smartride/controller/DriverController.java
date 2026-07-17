package com.smartride.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smartride.entity.Driver;
import com.smartride.entity.Ride;
import com.smartride.repository.DriverRepository;
import com.smartride.repository.RideRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class DriverController {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DriverRepository driverRepository;

  @GetMapping("/driver/dashboard")
public String dashboard(HttpSession session, Model model) {

    Driver driver = (Driver) session.getAttribute("driver");

    if (driver == null) {
        return "redirect:/login";
    }

    model.addAttribute("driver", driver);
String error =
        (String) session.getAttribute("error");

if(error != null){
    model.addAttribute("error", error);
    session.removeAttribute("error");
}
    // Ride Requests
    List<Ride> requests =
            rideRepository.findByDriverAndStatus(driver, "REQUESTED");
    model.addAttribute("requests", requests);

    // Active Rides
    List<Ride> activeRides =
            rideRepository.findByDriverAndStatus(driver, "ACTIVE");
    model.addAttribute("activeRides", activeRides);

    // Dashboard Statistics
    long completed =
            rideRepository.countByDriverAndStatus(driver, "COMPLETED");

    long active =
            rideRepository.countByDriverAndStatus(driver, "ACTIVE");

    double earnings =
            rideRepository.findByDriver(driver)
                    .stream()
                    .filter(r -> "COMPLETED".equals(r.getStatus()))
                    .mapToDouble(Ride::getFare)
                    .sum();

    model.addAttribute("completed", completed);
    model.addAttribute("active", active);
    model.addAttribute("earnings", earnings);

    return "driver/dashboard";
}
    @GetMapping("/driver/history")
public String history(HttpSession session, Model model) {

    Driver driver = (Driver) session.getAttribute("driver");

    if(driver == null){
        return "redirect:/login";
    }

    List<Ride> rides = rideRepository.findByDriver(driver);

    model.addAttribute("rides", rides);

    return "driver/history";
}

  @PostMapping("/driver/acceptRide")
public String acceptRide(
        @RequestParam Long rideId,
        HttpSession session) {

    Driver driver =
            (Driver) session.getAttribute("driver");

    long activeRideCount =
            rideRepository.countByDriverAndStatus(
                    driver,
                    "ACTIVE");

    if(activeRideCount > 0) {

        session.setAttribute(
                "alert",
                "You already have an active ride. Complete it first.");

        return "redirect:/driver/dashboard";
    }

    Ride ride =
            rideRepository.findById(rideId)
                          .orElse(null);

    if(ride != null) {

        ride.setStatus("ACTIVE");

        driver.setAvailable(false);

        driverRepository.save(driver);

        rideRepository.save(ride);
    }

    return "redirect:/driver/dashboard";
}
    @PostMapping("/driver/completeRide")
    public String completeRide(@RequestParam Long rideId) {

        Ride ride = rideRepository.findById(rideId).orElse(null);

        if (ride != null) {

            ride.setStatus("COMPLETED");

            Driver driver = ride.getDriver();

            driver.setAvailable(true);

            driverRepository.save(driver);

            rideRepository.save(ride);
        }

        return "redirect:/driver/dashboard";
    }
    @PostMapping("/driver/rejectRide")
public String rejectRide(@RequestParam Long rideId) {

    Ride ride = rideRepository.findById(rideId).orElse(null);

    if (ride != null) {

        ride.setStatus("REJECTED");

        rideRepository.save(ride);
    }

    return "redirect:/driver/dashboard";
}
    @GetMapping("/driver/profile")
public String profile(HttpSession session, Model model) {

    Driver driver = (Driver) session.getAttribute("driver");

List<Ride> requests =
        rideRepository.findByDriverAndStatus(driver,"REQUESTED");

model.addAttribute("requests", requests);

long completed =
        rideRepository.countByDriverAndStatus(driver,"COMPLETED");

long active =
        rideRepository.countByDriverAndStatus(driver,"ACTIVE");

double earnings =
        rideRepository.findByDriver(driver)
                .stream()
                .filter(r -> "COMPLETED".equals(r.getStatus()))
                .mapToDouble(Ride::getFare)
                .sum();
List<Ride> activeRides =
        rideRepository.findByDriverAndStatus(
                driver,
                "ACTIVE");

model.addAttribute(
        "activeRides",
        activeRides);
model.addAttribute("completed", completed);
model.addAttribute("active", active);
model.addAttribute("earnings", earnings);
    if(driver == null){
        return "redirect:/login";
    }

    model.addAttribute("driver", driver);

    return "driver/profile";
}
}