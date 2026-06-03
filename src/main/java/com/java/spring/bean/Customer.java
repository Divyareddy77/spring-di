package com.java.spring.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/*@Data
@NoArgsConstructor*/
public class Customer {
    private int id;
    private String name;
    private String email;
    private String phone;
    //private Address address;
    private List<Address> addresses;

    public Customer() {
        System.out.println("customer constructor is called");
    }

    public Customer(int id, String name, String email, String phone) {
        System.out.println("customer constructor(id,name,email,phone) called");
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    /*public Customer(Address address){
        System.out.println("customer(address) constructor is called");
        this.address = address;
    }*/
    public Customer(List<Address> addresses){
        this.addresses = addresses;
    }


    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", addresses=" + addresses +
                '}';
    }
}
