package com.hex.ecom.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hex.ecom.model.Customer;
import com.hex.ecom.model.CustomerProduct;
import com.hex.ecom.model.Product;
import com.hex.ecom.repository.CustomerProductRepository;

@Service
public class CustomerProductService {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private  ProductService productService;

    @Autowired 
    private CustomerProductRepository customerProductRepository;

    public void addCustomerProduct(long customerId,long productId,int quantity){
        Customer customer=customerService.getById(customerId);
       
        Product product= productService.getById(productId);
            

        double totalCost = product.getPrice() * quantity;
        CustomerProduct customerProduct=new CustomerProduct();
        customerProduct.setCustomer(customer);
        customerProduct.setProduct(product);
        customerProduct.setQuantity(quantity);
customerProduct.setTotalCost(totalCost);
customerProduct.setDateOfPurchase(LocalDate.now());
        customerProductRepository.save(customerProduct);

    }
}
