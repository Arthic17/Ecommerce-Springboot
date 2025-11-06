package com.hex.ecom.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hex.ecom.dto.VendorDto;
import com.hex.ecom.repository.VendorRepository;

@Service
public class VendorService {
    private VendorRepository vendorRepository;

    public VendorService(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }
public List<VendorDto> getVendorWithProductCount(){
    return vendorRepository.getVendorWithProductCount();
}
}
