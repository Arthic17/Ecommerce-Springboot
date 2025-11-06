package com.hex.ecom.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hex.ecom.exception.InvalidIdException;
import com.hex.ecom.model.Customer;
import com.hex.ecom.repository.CustomerRepository;
@Service
public class CustomerService {
       @Autowired
    private CustomerRepository customerRepository;
     

    public Customer getById(long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(()-> new InvalidIdException("Customer Id Invalid"));
        return customer;
    }
}
