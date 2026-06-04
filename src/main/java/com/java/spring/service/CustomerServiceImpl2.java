package com.java.spring.service;

import com.java.spring.bean.Customer;
import com.java.spring.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl2 implements CustomerService{
    private final CustomerRepository customerRepository;

    @Override
    public Customer save(Customer customer) {
        this.customerRepository.save(customer);
        return customer;
    }
}
