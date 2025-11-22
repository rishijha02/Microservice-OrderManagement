package com.rishi.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rishi.payment.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Integer> {

}
