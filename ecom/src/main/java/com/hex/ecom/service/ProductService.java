package com.hex.ecom.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hex.ecom.dto.ProductDto;
import com.hex.ecom.dto.ProductReqDto;
import com.hex.ecom.enums.Category;
import com.hex.ecom.enums.SortDirection;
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

    // Add Product
    public Product addProduct(long vendorId, ProductReqDto dto) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new InvalidIdException("Vendor Id Invalid"));
        Product product = productMapper.toEntity(dto, vendor);
        return productRepository.save(product);
    }

    // Get Products by Category
    public List<Product> getProductsByCategory(Category category) {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getCategory().equals(category))
                .toList();
    }

    // Sort Products by Price (ASC/DESC) with Pagination
    public List<Product> getProductsSortedByPrice(SortDirection sortDirection, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<Product> allProducts = productRepository.findAll(pageable).getContent();

        return allProducts.stream()
                .sorted((p1, p2) -> sortDirection == SortDirection.ASC
                        ? Double.compare(p1.getPrice(), p2.getPrice())
                        : Double.compare(p2.getPrice(), p1.getPrice()))
                .toList();
    }

    // Group Products by Category and Count
    public Map<String, Integer> groupByCategory() {
        List<Product> products = productRepository.findAll();

        Map<Category, List<Product>> map =
                products.stream()
                        .collect(Collectors.groupingBy(Product::getCategory));

        Map<String, Integer> mapResp = new HashMap<>();
        map.forEach((key, value) -> mapResp.put(key.toString(), value.size()));

        return mapResp;
    }

    // Get Product by ID
    public Product getById(long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new InvalidIdException("Product Id Invalid"));
    }

    // Get Products with Customer Count
    public List<ProductDto> getProductWithCustomerCount() {
        return productRepository.getProductWithCustomerCount();
    }
}
