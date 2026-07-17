package com.smartride.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.smartride.entity.Customer;
import com.smartride.entity.Driver;
import com.smartride.entity.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {

    List<Ride> findByCustomer(Customer customer);

    List<Ride> findByDriverAndStatus(
            Driver driver,
            String status);
List<Ride> findByCustomerAndCustomerVisibleTrue(
        Customer customer);
    List<Ride> findByDriver(Driver driver);

    List<Ride> findByCustomerAndStatusNot(
            Customer customer,
            String status);

    long countByDriverAndStatus(
            Driver driver,
            String status);

    Ride findTopByCustomerOrderByIdDesc(
            Customer customer);

    @Query("""
           SELECT AVG(r.rating)
           FROM Ride r
           WHERE r.driver.id = :driverId
           AND r.rating IS NOT NULL
           """)
    Double findAverageRatingByDriver(
            @Param("driverId") Long driverId);
}