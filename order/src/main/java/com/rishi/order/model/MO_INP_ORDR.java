package com.rishi.order.model;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class MO_INP_ORDR {

    String ordrId;
    BigDecimal amnt;
    String message;
    

}
