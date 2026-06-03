package com.java.spring.bean;

import java.util.List;

public class Product {
    private int id;
    private String name;
    private int maxRetailPrice;
    //private Order order;
    private List<Order> orders;

    public Product() {
        System.out.println("Product constructor is called");
    }

    public Product(int id, String name, int maxRetailPrice) {
        this.id = id;
        this.name = name;
        this.maxRetailPrice = maxRetailPrice;
    }

    /*public Product(Order order) {
        this.order = order;
    }*/

    public Product(List<Order> orders) {
        this.orders = orders;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", maxRetailPrice=" + maxRetailPrice +
                ", order=" + orders +
                '}';
    }
}
