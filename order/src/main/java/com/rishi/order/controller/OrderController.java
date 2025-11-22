package com.rishi.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.rishi.order.model.Order_Details;
import com.rishi.order.service.orderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    orderService orderService;

    @GetMapping("/allorders")
    public List<Order_Details> getallorders()
    {
        return orderService.findallorders();
    }

    @PostMapping("/saveOrder")
    public String createorder(@RequestBody Order_Details ord)
    {
        return orderService.createOrder(ord);
    }

}
