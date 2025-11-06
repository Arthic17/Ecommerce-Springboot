package com.hex.ecom.dto;

public record ProductDto(
     long id,
     String title,
   double price,
   long numberOfCustomers
) {
    
}
