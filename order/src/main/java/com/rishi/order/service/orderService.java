package com.rishi.order.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.cloud.client.loadbalancer.LoadBalanced;
//import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.rishi.order.model.MO_INP_ORDR;
import com.rishi.order.model.Order_Details;
import com.rishi.order.respository.OrderRepository;

@Service
public class orderService {

    @Autowired
    OrderRepository orderRepository;

   @Autowired
    private RestTemplate restTemplate;

    @Autowired
    KafkaProducerService kafkaProducerService;


    public List<Order_Details> findallorders()
    {
        return orderRepository.findAll();
    }

    public String createOrder(Order_Details ord)
    {
        MO_INP_ORDR mo_INP_ORDR=new MO_INP_ORDR();

        if(ord !=null)
        {
            if(!isCustomerExist(ord.getCstId()) )
            {
                return "Customer Not Found"; 
            }

            if (!isProductExist(ord.getPrdId()))
            {
                return "Product Not Found";
            }
            ord.setStat("CREATED");
            orderRepository.save(ord);
            mo_INP_ORDR.setAmnt(ord.getAmnt());
            mo_INP_ORDR.setOrdrId(ord.getOrderId());
            kafkaProducerService.sendMessage("order_created", ord.getOrderId(), mo_INP_ORDR);
                
        }
        return "Order Saved Successfully";

    }

    public boolean isCustomerExist(String cstId)
    {
        try
        {
            String url = "http://apigateway:8084/customer/findcust?cstid=" + cstId;
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        return response.getStatusCode().is2xxSuccessful() && 
               response.getBody() != null && 
               !response.getBody().isEmpty();
    } catch (HttpClientErrorException.NotFound e) {
        System.out.println("Customer NOT FOUND: "+cstId);
        return false;
    } catch (Exception ex) {
        System.out.println("Error validating customer: " + ex.getMessage());
        return false;
    }
    }
    
    public boolean isProductExist(String prdid)
    {
        try
        {
            String url = "http://apigateway:8084/product/findprd?pid=" + prdid;
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            

        return response.getStatusCode().is2xxSuccessful() && 
               response.getBody() != null && 
               !response.getBody().isEmpty();
    } catch (HttpClientErrorException.NotFound e) {
        System.out.println("Product NOT FOUND: "+prdid);
        return false;
    } catch (Exception ex) {
        System.out.println("Error validating product: " + ex.getMessage());
        return false;
    }
    }

    public void UpdateOrder(MO_INP_ORDR mo_INP_ORDR)
    {
        Order_Details ord=orderRepository.findByOrderId(mo_INP_ORDR.getOrdrId());
        System.out.println("Update Order Getting called");
        if(mo_INP_ORDR.getMessage().equals("CONFIRMED"))
        ord.setStat("ACCEPTED");

        else
        {
            ord.setStat("REJECTED");
        }
        orderRepository.save(ord);
    }

}
