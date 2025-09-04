package com.raghav.order.helper;

import com.raghav.order.entiry.OrderDetailsEntity;
import com.raghav.order.entiry.OrderEntity;
import com.raghav.order.model.OrderDetailsModel;
import com.raghav.order.model.OrderModel;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class OrderHelper {
    public static OrderModel mapOrderEntityToModel(OrderEntity orderEntity){
        OrderModel orderModel= new OrderModel();
        orderModel.setId(orderEntity.getId());
        orderModel.setCustomerId(orderEntity.getCustomerId());
         return orderModel;
    }

    public static OrderEntity mapOrderModelToEntity(OrderModel orderModel){
        OrderEntity orderEntity= new OrderEntity();
        orderEntity.setCustomerId(orderModel.getCustomerId());
        orderEntity.setOrderDate(new Date());
        orderEntity.setTotalAmount(orderModel.getTotalAmount());
        Set<OrderDetailsModel> entitySet=orderModel.getOrderDetailsList();
       Set<OrderDetailsEntity> orderList= new HashSet<>();
        for(OrderDetailsModel o:entitySet){
            OrderDetailsEntity entity= new OrderDetailsEntity();
            entity.setOrderEntity(orderEntity);
            entity.setOrderPrice(o.getOrderPrice());
            entity.setQuantity(o.getQuantity());
            entity.setProductId(o.getProductId());
            orderList.add(entity);
        }
        orderEntity.setOrderDetailsList(orderList);
        return orderEntity;
    }
}
