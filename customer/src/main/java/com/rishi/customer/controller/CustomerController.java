package com.rishi.customer.controller;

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

import com.rishi.customer.model.Customer;
import com.rishi.customer.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/getAll")
    public List<Customer> findallcustomer()
    {
        return customerService.findallcustomer();
    }

    @PostMapping("/register")
    public Customer Createuser(@RequestBody Customer cst)
    {   
      return  customerService.savecustomer(cst);

    }


     @GetMapping("/findcust")
    public ResponseEntity<?> findcustomerbyId(@RequestParam String cstid)
    {
        Customer cst= customerService.findByCustomerId(cstid);
        if (cst == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Customer not found");
        }

    return ResponseEntity.ok(cst);
    }

}
