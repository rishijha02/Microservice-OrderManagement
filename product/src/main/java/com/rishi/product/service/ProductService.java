package com.rishi.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rishi.product.model.Product;
import com.rishi.product.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository ;

    public List<Product> findAllproduct()
    {
        return productRepository.findAll();
    }

    public Product findbyProductId(String pid)
    {
       return productRepository.findByPid(pid);
    }

    public Product createProduct(Product pid)
    {
        if(pid !=null)
        productRepository.save(pid);

        return pid;
        
    }
}
