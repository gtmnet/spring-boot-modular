package com.test.payment.internal.service;

import com.test.payment.api.PaymentService;
import com.test.payment.api.dto.PaymentRequest;
import com.test.payment.api.dto.PaymentResponse;
import com.test.payment.api.dto.PaymentStatus;
import com.test.payment.api.event.PaymentCompletedEvent;
import com.test.payment.internal.entity.PaymentEntity;
import com.test.payment.internal.repository.PaymentRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final ApplicationEventPublisher eventPublisher;

    PaymentServiceImpl(PaymentRepository paymentRepository,
                       ApplicationEventPublisher eventPublisher) {
        this.paymentRepository = paymentRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        // Create payment entity
        PaymentEntity payment = new PaymentEntity(
                request.getOrderId(),
                request.getAmount(),
                request.getMethod()
        );

        // Simulate payment processing
        payment.markAsProcessing();
        payment = paymentRepository.save(payment);

        // Simulate successful payment (in real scenario, would call external payment gateway)
        payment.markAsCompleted();
        payment = paymentRepository.save(payment);

        // Publish event
        eventPublisher.publishEvent(new PaymentCompletedEvent(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                Instant.now()
        ));

        return new PaymentResponse(payment.getId(), payment.getStatus());
    }

    @Override
    public PaymentStatus getPaymentStatus(String paymentId) {
        return paymentRepository.findById(paymentId)
                .map(PaymentEntity::getStatus)
                .orElseThrow(() -> new RuntimeException("Payment not found: " + paymentId));
    }

    @Override
    @Transactional
    public void refundPayment(String paymentId) {
        PaymentEntity payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found: " + paymentId));

        payment.markAsRefunded();
        paymentRepository.save(payment);
    }
}
