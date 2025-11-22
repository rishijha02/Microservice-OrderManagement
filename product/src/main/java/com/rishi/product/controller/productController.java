package com.rishi.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rishi.product.model.Product;
import com.rishi.product.service.ProductService;

@RestController
@RequestMapping("/product")
public class productController {

    @Autowired
    ProductService productService;

    @GetMapping("/allproducts")
    public ResponseEntity<List<Product>> getAllProducts() {
    List<Product> products = productService.findAllproduct();
    System.out.println("Products sent: " + products);
    return ResponseEntity.ok(products);
    }
    // public List<Product> findAllproduct()
    // {
    //     return productService.findAllproduct();
    // }

    @GetMapping("/findprd")
    public Product findProductbyId(@RequestParam String pid)
    {
        return productService.findbyProductId(pid);
    }


     @PostMapping("/newproduct")
    public ResponseEntity<?> createProduct(@RequestBody Product prd)
    {   
        Product prod= productService.createProduct(prd);
        if (prod == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Product not found");
        }

    return ResponseEntity.ok(prod);

    }
}
