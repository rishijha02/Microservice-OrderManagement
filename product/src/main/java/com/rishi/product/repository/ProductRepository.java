package com.rishi.product.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.rishi.product.model.Product;

public interface ProductRepository  extends JpaRepository <Product,Integer>{

    Product findByPid(String pid) ;

}
