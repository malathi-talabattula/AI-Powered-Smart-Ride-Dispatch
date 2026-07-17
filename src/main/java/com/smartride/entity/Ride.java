package com.smartride.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ride")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    private String pickup;

    private String destination;

    private Double distance;

    private Boolean customerVisible = true;

    private Double fare;

    private String status;

    private Integer rating;

    @Column(name = "ride_date")
    private LocalDateTime rideDate;

    public Ride() {
    }

    public Long getId() {
        return id;
    }



    public Customer getCustomer() {
        return customer;
    }

    public Driver getDriver() {
        return driver;
    }

    public String getPickup() {
        return pickup;
    }

    public String getDestination() {
        return destination;
    }

    public Double getDistance() {
        return distance;
    }

    public Boolean getCustomerVisible() {
    return customerVisible;
}

public void setCustomerVisible(Boolean customerVisible) {
    this.customerVisible = customerVisible;
}

    public Double getFare() {
        return fare;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getRideDate() {
        return rideDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void setPickup(String pickup) {
        this.pickup = pickup;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public void setFare(Double fare) {
        this.fare = fare;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setRideDate(LocalDateTime rideDate) {
        this.rideDate = rideDate;
    }
        public Integer getRating() {
    return rating;
}

public void setRating(Integer rating) {
    this.rating = rating;
}
}