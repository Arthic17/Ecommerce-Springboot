package com.hex.ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hex.ecom.dto.VendorDto;
import com.hex.ecom.model.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long> {

    @Query("""
            select new com.hex.ecom.dto.VendorDto(v.id, v.name, v.city, COUNT(p.id))
            from Vendor v left join Product p on p.vendor.id = v.id
            group by v.id, v.name, v.city
            """)
    List<VendorDto> getVendorWithProductCount();
}
