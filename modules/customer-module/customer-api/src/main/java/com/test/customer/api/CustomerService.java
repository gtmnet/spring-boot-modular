package com.test.customer.api;

import com.test.customer.api.dto.CustomerResponse;

public interface CustomerService {
    CustomerResponse getCustomer(String customerId);
    CustomerResponse createCustomer(String name, String email);
}
