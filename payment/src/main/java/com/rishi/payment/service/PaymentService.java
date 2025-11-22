
package com.rishi.payment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rishi.payment.model.Payment;
import com.rishi.payment.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    PaymentRepository paymentRepository;

    public List<Payment> getAllPayments()
    {
        return paymentRepository.findAll();
    }

    public void savepayment(Payment pmt)
    {
        if(pmt!=null)
        {
         paymentRepository.save(pmt);
        }
    }

}
