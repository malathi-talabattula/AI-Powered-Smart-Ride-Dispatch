package com.smartride.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smartride.entity.Customer;
import com.smartride.entity.Driver;
import com.smartride.entity.Ride;
import com.smartride.repository.DriverRepository;
import com.smartride.repository.RideRepository;
import com.smartride.service.MLDemandPredictionService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

    @Autowired
    private MLDemandPredictionService demandPredictionService;

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DriverRepository driverRepository;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session,
                            Model model) {

        Customer customer =
                (Customer) session.getAttribute("customer");

        if (customer == null) {
            return "redirect:/login";
        }

        model.addAttribute("customer", customer);

        model.addAttribute(
        "rides",
        rideRepository.findByCustomerAndCustomerVisibleTrue(
                customer));

        // Demand Prediction
        model.addAttribute(
                "demand",
                demandPredictionService.predictDemand());

        String error =
                (String) session.getAttribute("error");

        if (error != null) {

            model.addAttribute("error", error);

            session.removeAttribute("error");
        }

        return "customer/dashboard";
    }

    @PostMapping("/customer/deleteRide")
public String deleteRide(@RequestParam Long rideId) {

    Ride ride =
            rideRepository.findById(rideId)
                          .orElse(null);

    if(ride != null) {

        ride.setCustomerVisible(false);

        rideRepository.save(ride);
    }

    return "redirect:/dashboard";
}

   @GetMapping("/customer/history")
public String history(
        HttpSession session,
        Model model) {

    Customer customer =
            (Customer) session.getAttribute("customer");

    if(customer == null) {
        return "redirect:/login";
    }

    List<Ride> rides =
            rideRepository.findByCustomer(customer);

    model.addAttribute("rides", rides);

    return "customer/history";
}

    @PostMapping("/customer/rateDriver")
    public String rateDriver(
            @RequestParam Long rideId,
            @RequestParam Integer rating) {

        Ride ride =
                rideRepository.findById(rideId)
                        .orElse(null);

        if (ride == null) {
            return "redirect:/dashboard";
        }

        ride.setRating(rating);

        rideRepository.save(ride);

        Driver driver = ride.getDriver();

        Double avgRating =
                rideRepository.findAverageRatingByDriver(
                        driver.getId());

        if (avgRating != null) {

            driver.setRating(avgRating);

            driverRepository.save(driver);
        }

        return "redirect:/dashboard";
    }
}