package com.test.payment.api.event;

import java.math.BigDecimal;
import java.time.Instant;

public class PaymentCompletedEvent {
    private String paymentId;
    private String orderId;
    private BigDecimal amount;
    private Instant timestamp;

    public PaymentCompletedEvent() {
    }

    public PaymentCompletedEvent(String paymentId, String orderId, BigDecimal amount, Instant timestamp) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
