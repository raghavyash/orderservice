package com.raghav.order.controller;

import com.raghav.order.entiry.OrderEntity;
import com.raghav.order.helper.OrderHelper;
import com.raghav.order.model.OrderModel;
import com.raghav.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/order")
public class OrderController {
@Autowired
private OrderService orderService;
    @GetMapping("/getOrderDetail/{orderId}")
    public ResponseEntity<OrderModel> getData(@PathVariable("orderId") Long orderId){
        OrderModel orderModel=orderService.findByOrderId(orderId);
        return new ResponseEntity<>(orderModel,HttpStatus.OK);
    }
    @PostMapping("/new/save")
    public ResponseEntity<String> getData(@RequestBody OrderModel order ){
         OrderModel orderModel=orderService.saveNewOrderRequest(OrderHelper.mapOrderModelToEntity(order));
        return new ResponseEntity<>("Order Placed Successfully",HttpStatus.OK);
    }
}
