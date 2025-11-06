package com.hex.ecom.repository;

<<<<<<< HEAD
import com.hex.ecom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
=======
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hex.ecom.dto.ProductDto;
import com.hex.ecom.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("""
            select new com.hex.ecom.dto.ProductDto(p.id,p.title,p.price,COUNT(DISTINCT cp.customer.id))
            from Product p join CustomerProduct cp on cp.product.id=p.id 
            group by p.id,p.price,p.title
            """)
            List<ProductDto> getProductWithCustomerCount();
>>>>>>> 500e90c (POST,GET with Streams,Filters)
}
