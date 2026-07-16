package com.smartride.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.smartride.entity.Customer;
@Repository
public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    Customer findByEmail(String email);
}