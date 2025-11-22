package com.rishi.customer.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rishi.customer.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Integer>{

    Customer findByCustId(String custId);

}
