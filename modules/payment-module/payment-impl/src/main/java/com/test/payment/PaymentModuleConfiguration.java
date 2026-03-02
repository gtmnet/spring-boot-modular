package com.test.payment;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@ComponentScan(basePackages = "com.test.payment.internal")
@EnableAsync
public class PaymentModuleConfiguration {
    // This is the only public class that enables the module
    // All implementations are in 'internal' package
}
