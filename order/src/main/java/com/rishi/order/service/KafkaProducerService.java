package com.rishi.order.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private  KafkaTemplate<String, Object> kafkaTemplate;

    public  KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic,String key, Object value) {
        kafkaTemplate.send(topic, key,value);
        System.out.println("✅ Message sent to Kafka topic from order service [" + topic + "]: " + " Key- " +key  +" Value : " + value);
    }

}
