package com.java.spring.controller;

import com.java.spring.bean.Customer;
import com.java.spring.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    public Customer save(Customer customer){
        System.out.println("CustomerController "+ customer);
        this.customerService.save(customer);
        return customer;
    }

}
