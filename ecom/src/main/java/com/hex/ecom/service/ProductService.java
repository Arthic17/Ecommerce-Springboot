package com.hex.ecom.service;
<<<<<<< HEAD
import com.hex.ecom.enums.SortDirection;
import org.springframework.data.domain.Pageable;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
=======
import java.util.HashMap;
import java.util.List;
import java.util.Map;
>>>>>>> 500e90c (POST,GET with Streams,Filters)
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
<<<<<<< HEAD
import org.springframework.stereotype.Service;

import com.hex.ecom.dto.ProductReqDto;
import com.hex.ecom.enums.Category;
=======
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hex.ecom.dto.ProductDto;
import com.hex.ecom.dto.ProductReqDto;
import com.hex.ecom.enums.Category;
import com.hex.ecom.enums.SortDirection;
>>>>>>> 500e90c (POST,GET with Streams,Filters)
import com.hex.ecom.exception.InvalidIdException;
import com.hex.ecom.mapper.ProductMapper;
import com.hex.ecom.model.Product;
import com.hex.ecom.model.Vendor;
import com.hex.ecom.repository.ProductRepository;
import com.hex.ecom.repository.VendorRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private ProductMapper productMapper;

    public Product addProduct(long vendorId, ProductReqDto dto) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new InvalidIdException("Vendor Id Invalid"));

        Product product = productMapper.toEntity(dto, vendor);
        return productRepository.save(product);
    }


   public List<Product> getProductsByCategory(Category category) {
    return productRepository.findAll()
            .stream()
            .filter(p -> p.getCategory().equals(category))
            .toList();
}

public List<Product> getProductsSortedByPrice(SortDirection sortDirection, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    List<Product> allProducts = productRepository.findAll(pageable).getContent();

    return allProducts.stream()
            .sorted((p1, p2) -> sortDirection == SortDirection.ASC
                    ? Double.compare(p1.getPrice(), p2.getPrice())
                    : Double.compare(p2.getPrice(), p1.getPrice()))
            .toList();
}


public Map<String, Integer> groupByCategory() {
    List<Product> products = productRepository.findAll();

    Map<Category, List<Product>> map =
            products.stream()
                    .collect(Collectors.groupingBy(Product::getCategory));

    Map<String, Integer> mapResp = new HashMap<>();
    map.entrySet().forEach(entry -> {
        mapResp.put(entry.getKey().toString(), entry.getValue().size());
    });

    return mapResp;
}

<<<<<<< HEAD


=======
 public Product getById(long productId) {
        return productRepository.findById(productId)
                .orElseThrow(()->new InvalidIdException("Product Id Invalid"));
    }
public List<ProductDto> getProductWithCustomerCount(){
    return productRepository.getProductWithCustomerCount();
}
>>>>>>> 500e90c (POST,GET with Streams,Filters)

}

