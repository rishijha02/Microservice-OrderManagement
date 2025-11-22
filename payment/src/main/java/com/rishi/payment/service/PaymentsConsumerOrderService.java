package com.rishi.payment.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import com.rishi.payment.model.MO_INP_ORDR;

@Service
public class PaymentsConsumerOrderService {


    @Autowired
    PaymentService paymentService;

    @Autowired
    KafkaProducerPaymentService kafkaProducerPaymentService;

    

    @KafkaListener(topics = "order_created", groupId = "order-group")
    public void listenOrderService(
        @Header(KafkaHeaders.RECEIVED_KEY) String key,
        @Payload MO_INP_ORDR message
    )
    {
        String ordrId=message.getOrdrId();
        //BigDecimal amnt=message.getAmnt();
        System.out.println("Reading from order create event");
        boolean success= new Random().nextBoolean();

        if(success)
        {
            kafkaProducerPaymentService.sendMessage("payment_status", ordrId, "ACCEPTED");
        }
        else
        {
            kafkaProducerPaymentService.sendMessage("payment_status", ordrId, "REJECTED");
        }
    }

}
