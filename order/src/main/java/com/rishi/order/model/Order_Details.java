package com.rishi.order.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.Data;
import jakarta.validation.constraints.*;

@Entity
@Data
public class Order_Details {

    

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        Integer Sno;

        @Column(unique = true)
        String orderId;

        @NotBlank(message = "orderName cannot be empty")
        @Size(min = 2, max = 10, message = "Name must be between 2-30 characters")
        String orderName;
        String cstId;
        String prdId;
        String stat;
        BigDecimal amnt;

       
        String ordQty;

        @PrePersist
    public void prePersist() {
        this.orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
