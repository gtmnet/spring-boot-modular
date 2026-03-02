package com.test.inventory;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.test.inventory.internal")
public class InventoryModuleConfiguration {
    // This is the only public class that enables the module
    // All implementations are in 'internal' package
}
