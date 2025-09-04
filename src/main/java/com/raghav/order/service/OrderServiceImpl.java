package com.raghav.order.service;

import com.raghav.order.entiry.OrderEntity;
import com.raghav.order.helper.OrderHelper;
import com.raghav.order.model.OrderModel;
import com.raghav.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {
@Autowired
private OrderRepository orderRepository;
    @Override
    public OrderModel saveNewOrderRequest(OrderEntity orderEntity) {
      OrderEntity entity= orderRepository.save(orderEntity);
        return OrderHelper.mapOrderEntityToModel(entity);
    }
    public  OrderModel findByOrderId(Long orderId){
        Optional<OrderEntity> orderEntity =orderRepository.findById(orderId);
         return OrderHelper.mapOrderEntityToModel(orderEntity.get());
    }

}
