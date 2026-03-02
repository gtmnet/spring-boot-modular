package com.test.customer;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.test.customer.internal")
public class CustomerModuleConfiguration {
    // This is the only public class that enables the module
    // All implementations are in 'internal' package
}
