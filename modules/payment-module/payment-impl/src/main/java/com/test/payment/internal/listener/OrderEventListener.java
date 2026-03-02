package com.test.payment.internal.listener;

import com.test.order.api.event.OrderCreatedEvent;
import com.test.payment.api.PaymentService;
import com.test.payment.api.dto.PaymentMethod;
import com.test.payment.api.dto.PaymentRequest;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
class OrderEventListener {

    private final PaymentService paymentService;

    OrderEventListener(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @EventListener
    @Async
    void handleOrderCreated(OrderCreatedEvent event) {
        // Process payment asynchronously when order is created
        PaymentRequest paymentRequest = new PaymentRequest(
                event.getOrderId(),
                event.getAmount(),
                PaymentMethod.CREDIT_CARD // Default method for demo
        );

        paymentService.processPayment(paymentRequest);
    }
}
