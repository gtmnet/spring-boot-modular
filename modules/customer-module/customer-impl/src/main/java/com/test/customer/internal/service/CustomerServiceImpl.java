package com.test.customer.internal.service;

import com.test.customer.api.CustomerService;
import com.test.customer.api.dto.CustomerResponse;
import com.test.customer.internal.entity.CustomerEntity;
import com.test.customer.internal.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponse getCustomer(String customerId) {
        CustomerEntity customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + customerId));
        return toResponse(customer);
    }

    @Override
    @Transactional
    public CustomerResponse createCustomer(String name, String email) {
        CustomerEntity customer = new CustomerEntity(name, email);
        customer = customerRepository.save(customer);
        return toResponse(customer);
    }

    private CustomerResponse toResponse(CustomerEntity entity) {
        return new CustomerResponse(
                entity.getId(),
                entity.getName(),
                entity.getEmail()
        );
    }
}
