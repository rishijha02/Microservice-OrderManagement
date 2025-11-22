package com.rishi.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;

import org.springframework.stereotype.Service;

import com.rishi.order.model.MO_INP_ORDR;

@Service
public class KafkaConsumerService {


    @Autowired
    orderService orderService;

    @KafkaListener(topics = "payment_status", groupId = "order-group")
    public void listenFromPaymentService(@Header(KafkaHeaders.RECEIVED_KEY) String key,
        String message)
    {
        MO_INP_ORDR mo_INP_ORDR=new MO_INP_ORDR();
        mo_INP_ORDR.setOrdrId(key);
        System.out.println("Reading from Topic Payment Status");
        if(message.equals("ACCEPTED"))
        {
            mo_INP_ORDR.setMessage("CONFIRMED");
            orderService.UpdateOrder(mo_INP_ORDR);
        }
        else
        {
            mo_INP_ORDR.setMessage("REJECTED");
            orderService.UpdateOrder(mo_INP_ORDR);
        }
    }

}
