package com.smartride.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smartride.entity.Customer;
import com.smartride.entity.Ride;
import com.smartride.service.RideService;

import jakarta.servlet.http.HttpSession;

@Controller
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping("/bookRide")
    public String bookRide(
            @RequestParam("pickup") String pickup,
            @RequestParam("destination") String destination,
            HttpSession session,
            Model model) {

        Customer customer =
                (Customer) session.getAttribute("customer");

        if (customer == null) {

            model.addAttribute(
                    "error",
                    "Customer Not Found");

            return "customer/dashboard";
        }

        Ride ride =
                rideService.bookRide(
                        customer,
                        pickup,
                        destination);

        if (ride == null) {

            model.addAttribute(
                    "error",
                    "No Driver Available");

            return "customer/dashboard";
        }

        model.addAttribute(
                "ride",
                ride);

        return "customer/tracking";
    }
}