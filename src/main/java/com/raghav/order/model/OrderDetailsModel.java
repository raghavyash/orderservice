package com.raghav.order.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderDetailsModel {
    private Long orderDetailsId;
    private Long orderId;
    private Long productId;
    private Integer quantity;
    private Double orderPrice;
}
