package com.smartride.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smartride.entity.Customer;
import com.smartride.entity.Driver;
import com.smartride.repository.CustomerRepository;
import com.smartride.repository.DriverRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String password,
            @RequestParam String role,
            Model model) {

        Driver existingDriver =
                driverRepository.findByEmail(email);

        Customer existingCustomer =
                customerRepository.findByEmail(email);

        if (existingDriver != null ||
                existingCustomer != null) {

            model.addAttribute(
                    "alert",
                    "Email already registered!");

            return "register";
        }

        if ("DRIVER".equals(role)) {

            Driver driver = new Driver();

            driver.setName(name);
            driver.setEmail(email);
            driver.setPhone(phone);
            driver.setPassword(password);
            driver.setAvailable(true);

            driverRepository.save(driver);

        } else {

            Customer customer = new Customer();

            customer.setName(name);
            customer.setEmail(email);
            customer.setPhone(phone);
            customer.setPassword(password);

            customerRepository.save(customer);
        }

        model.addAttribute(
                "success",
                "Registration Successful!");

        return "index";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Driver driver =
                driverRepository.findByEmail(email);

        if (driver != null) {

            if (driver.getPassword().equals(password)) {

                session.setAttribute(
                        "driver",
                        driver);

                return "redirect:/driver/dashboard";
            }

            model.addAttribute(
                    "alert",
                    "Invalid Password");

            return "login";
        }

        Customer customer =
                customerRepository.findByEmail(email);

        if (customer != null) {

            if (customer.getPassword().equals(password)) {

                session.setAttribute(
                        "customer",
                        customer);

                return "redirect:/dashboard";
            }

            model.addAttribute(
                    "alert",
                    "Invalid Password");

            return "login";
        }

        model.addAttribute(
                "alert",
                "Email Not Registered");

        return "login";
    }
}