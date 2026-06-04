package com.java.spring.service;

import com.java.spring.bean.Customer;
import com.java.spring.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


public interface CustomerService {
    Customer save(Customer customer);
}
