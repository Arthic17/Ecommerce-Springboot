package com.hex.ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hex.ecom.model.CustomerProduct;

public interface  CustomerProductRepository extends JpaRepository<CustomerProduct, Long> {
    
}
