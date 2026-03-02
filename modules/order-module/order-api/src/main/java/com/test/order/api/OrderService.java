package com.test.order.api;

import com.test.order.api.dto.CreateOrderRequest;
import com.test.order.api.dto.OrderResponse;

public interface OrderService {
    OrderResponse createOrder(CreateOrderRequest request);
    OrderResponse getOrder(String orderId);
    void cancelOrder(String orderId);
}
