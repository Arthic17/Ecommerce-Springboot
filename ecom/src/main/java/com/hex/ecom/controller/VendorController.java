package com.hex.ecom.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hex.ecom.dto.VendorDto;
import com.hex.ecom.service.VendorService;

@RestController
@RequestMapping("/api/vendor")
public class VendorController {
    @Autowired
    private VendorService vendorService;

    @GetMapping("/product")
    public List<VendorDto> getVendorWithProductCount(){
        return vendorService.getVendorWithProductCount();
    }
}
