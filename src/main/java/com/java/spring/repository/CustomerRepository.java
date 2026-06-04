package com.java.spring.repository;

import com.java.spring.bean.Customer;
import com.java.spring.util.CsvReader;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CustomerRepository {
    private final CsvReader csvReader;
    public void save(Customer customer){
        System.out.println("CustomerRepository "+customer);

    }
}
