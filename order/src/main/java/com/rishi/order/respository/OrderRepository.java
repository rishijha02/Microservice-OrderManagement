package com.rishi.order.respository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.rishi.order.model.Order_Details;

public interface OrderRepository  extends JpaRepository <Order_Details,Integer>{

    Order_Details findByOrderId(String ordrId);

}
