package com.smartride.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartride.entity.Driver;
import com.smartride.repository.DriverRepository;

@Service
public class DriverAssignmentService {

    @Autowired
    private DriverRepository driverRepository;

    public Driver assignDriver() {

    List<Driver> drivers = driverRepository.findByAvailableTrue();

    if (drivers.isEmpty()) {
        return null;
    }

    return drivers.get(0);
}
}