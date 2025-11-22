package com.rishi.customer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
//import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    Integer sno;

     @NotBlank(message = "CustomerName cannot be empty")
     @Size(min = 2, max = 10, message = "Name must be between 2-30 characters")
    String custName;


    String custId;

    @Column(unique = true)
    @NotBlank(message = "PhoneNumber cannot be empty")
     @Size(min = 10, max = 10, message = "PhoneNumber must be 10 characters")
    String phoneNo;

    @Column(unique = true)
    @Email(message = "Invalid email format")
    String email;


}
