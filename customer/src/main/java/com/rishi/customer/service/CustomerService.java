package com.rishi.customer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rishi.customer.model.Customer;
import com.rishi.customer.respository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;

    public List<Customer> findallcustomer()
    {
        return customerRepository.findAll();
    }

    public Customer savecustomer(Customer cst)
    {
        int randomNumber = (int) (Math.random() * 900_000_000) + 100_000_000;
        cst.setCustId(String.valueOf(randomNumber));
        if(cst!=null)
        customerRepository.save(cst);

        return cst;
    }

    public Customer findByCustomerId(String cstid)
    {
        return customerRepository.findByCustId(cstid);
    }


}
