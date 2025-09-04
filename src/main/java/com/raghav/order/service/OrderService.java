package com.raghav.order.service;

import com.raghav.order.entiry.OrderEntity;
import com.raghav.order.model.OrderModel;

public interface OrderService {
    OrderModel saveNewOrderRequest(OrderEntity orderEntity);

    OrderModel findByOrderId(Long orderId);
}
