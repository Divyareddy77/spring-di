package com.java.spring.bean;

public class Order {
    private int id;
    private String paymentMethod;

    public Order(int id, String paymentMethod) {
        this.id = id;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", paymentMethod='" + paymentMethod + '\'' +
                '}';
    }
}
