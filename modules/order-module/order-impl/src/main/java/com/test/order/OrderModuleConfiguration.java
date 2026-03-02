package com.test.order;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.test.order.internal")
public class OrderModuleConfiguration {
    // This is the only public class that enables the module
    // All implementations are in 'internal' package
}
