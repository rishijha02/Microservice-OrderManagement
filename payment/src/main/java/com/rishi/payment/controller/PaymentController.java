package com.rishi.payment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rishi.payment.model.Payment;
import com.rishi.payment.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @GetMapping("/getAllPayments")
    public List<Payment> getAllPayments()
    {
        return paymentService.getAllPayments();
    }

    @PostMapping("/savepayment")
    public Payment savePayment(@RequestBody Payment pmt)
    {
        paymentService.savepayment(pmt);

        return pmt;
    }
}
