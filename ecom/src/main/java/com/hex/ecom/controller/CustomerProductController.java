package com.hex.ecom.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hex.ecom.service.CustomerProductService;

@RestController
@RequestMapping("/api/customer/product")
public class CustomerProductController {
    @Autowired
    private CustomerProductService customerProductService;


    @PostMapping("/add/{customerId}/{productId}")
    public ResponseEntity<?> addCustomerProduct(
        @PathVariable long customerId,
        @PathVariable long productId,
         @RequestParam int quantity
    ){
         customerProductService.addCustomerProduct(customerId, productId,quantity);
    return ResponseEntity
            .created(URI.create(""))
            .body("Product Registered");
}
}
