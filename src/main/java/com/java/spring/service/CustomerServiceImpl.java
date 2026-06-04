package com.java.spring.service;

import com.java.spring.bean.Customer;
import com.java.spring.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Primary
public class CustomerServiceImpl implements CustomerService{
    private final CustomerRepository customerRepository;

    @Override
    public Customer save(Customer customer) {
        this.customerRepository.save(customer);
        return customer;
    }
}
