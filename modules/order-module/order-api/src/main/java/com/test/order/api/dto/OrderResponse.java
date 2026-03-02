package com.test.order.api.dto;

import java.math.BigDecimal;

public class OrderResponse {
    private String orderId;
    private String customerId;
    private OrderStatus status;
    private BigDecimal totalAmount;

    public OrderResponse() {
    }

    public OrderResponse(String orderId, String customerId, OrderStatus status, BigDecimal totalAmount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
