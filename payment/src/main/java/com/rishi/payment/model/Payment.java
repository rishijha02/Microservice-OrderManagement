package com.rishi.payment.model;

import java.math.BigDecimal;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.validation.constraints.*;

@Data
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer pymntId;

    @NotBlank(message = "orderId cannot be empty")
    String ordId;
    String stat;
    String dt;
    BigDecimal amount;


}
