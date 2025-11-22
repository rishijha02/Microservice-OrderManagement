package com.rishi.product.model;

import java.math.BigDecimal;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.validation.constraints.*;
@Entity
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer sno;

    @NotBlank(message = "productName cannot be empty")
    @Size(min = 2, max = 10, message = "Name must be between 2-30 characters")
    String pname;

    @Column(unique = true)
    String pid;

    //@NotBlank(message = "product quantity cannot be empty")
    Integer pqty;

    BigDecimal price;


}
