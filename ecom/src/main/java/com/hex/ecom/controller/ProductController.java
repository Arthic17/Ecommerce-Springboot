package com.hex.ecom.controller;


import java.util.List;
import java.util.Map;
<<<<<<< HEAD
import com.hex.ecom.enums.SortDirection;
=======

import com.hex.ecom.enums.SortDirection;

>>>>>>> 500e90c (POST,GET with Streams,Filters)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

<<<<<<< HEAD
=======
import com.hex.ecom.dto.ProductDto;
>>>>>>> 500e90c (POST,GET with Streams,Filters)
import com.hex.ecom.dto.ProductReqDto;
import com.hex.ecom.enums.Category;
import com.hex.ecom.model.Product;
import com.hex.ecom.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add/{vendorId}")
    public Product addProduct(@PathVariable long vendorId,
                              @Valid @RequestBody ProductReqDto productReqDto) {
        return productService.addProduct(vendorId, productReqDto);
    }


     @GetMapping("/filter/{category}")
    public List<Product> getProductsByCategory(@PathVariable Category category) {
        return productService.getProductsByCategory(category);
    }


    @GetMapping("/sort/{direction}")
public List<Product> getSortedProducts(
        @PathVariable SortDirection direction,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return productService.getProductsSortedByPrice(direction, page, size);
}

 @GetMapping("/count")
    public Map<String, Integer> getProductCountByCategory() {
        return productService.groupByCategory();
    }

<<<<<<< HEAD
=======
    @GetMapping("/customers/count")
    public List<ProductDto> getProductWithCustomerCount(){
        return productService.getProductWithCustomerCount();
    }

>>>>>>> 500e90c (POST,GET with Streams,Filters)
}

