package com.hex.ecom.mapper;

import com.hex.ecom.dto.ProductReqDto;
import com.hex.ecom.enums.Category;
import com.hex.ecom.model.Product;
import com.hex.ecom.model.Vendor;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductReqDto dto, Vendor vendor) {
        Product product = new Product();
        product.setTitle(dto.title());
        product.setDescription(dto.description());

        // Convert String to Enum
        Category category = Category.valueOf(dto.category().toUpperCase());
        product.setCategory(category);

        product.setPrice(dto.price());
        product.setVendor(vendor);
        return product;
    }
}
