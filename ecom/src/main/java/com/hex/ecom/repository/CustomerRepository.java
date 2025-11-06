package com.hex.ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hex.ecom.model.Customer;

public interface  CustomerRepository extends JpaRepository<Customer, Long> {
    
}
