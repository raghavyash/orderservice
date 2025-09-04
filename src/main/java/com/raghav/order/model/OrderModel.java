package com.raghav.order.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.Set;

@Getter
@Setter
public class OrderModel {
    private Long id;
    private String customerId;
    private Date orderDate;
    private Double totalAmount;
    private Set<OrderDetailsModel> orderDetailsList;

}
