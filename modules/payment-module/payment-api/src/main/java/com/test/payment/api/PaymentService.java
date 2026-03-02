package com.test.payment.api;

import com.test.payment.api.dto.PaymentRequest;
import com.test.payment.api.dto.PaymentResponse;
import com.test.payment.api.dto.PaymentStatus;

public interface PaymentService {
    PaymentResponse processPayment(PaymentRequest request);
    PaymentStatus getPaymentStatus(String paymentId);
    void refundPayment(String paymentId);
}
