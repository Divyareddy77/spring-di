package com.java.spring.bean;

public class Address {
    private String street;
    private String city;

    public Address(String street, String city) {
        System.out.println("Address constructor(street,city) is called");
        this.street = street;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
