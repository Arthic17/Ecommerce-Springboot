package com.hex.ecom.repository;

<<<<<<< HEAD
import com.hex.ecom.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
=======
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hex.ecom.dto.VendorDto;
import com.hex.ecom.model.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
   
    @Query("""
          select new com.hex.ecom.dto.VendorDto(v.id, v.name, v.city, COUNT(p.id))
          from Vendor v Left join Product p on p.vendor.id=v.id
          group by v.id,v.name,v.city  
            """ )
    List<VendorDto> getVendorWithProductCount();
>>>>>>> 500e90c (POST,GET with Streams,Filters)
}
