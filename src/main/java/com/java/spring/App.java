package com.java.spring;

import com.java.spring.bean.Address;
import com.java.spring.bean.Customer;
import com.java.spring.bean.Order;
import com.java.spring.bean.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
       /* Customer customer = context.getBean("customer1",Customer.class);
        System.out.println(customer);
        Customer customer1 = context.getBean("customer2",Customer.class);
        System.out.println(customer1);
        Customer customer2 = context.getBean("customer3",Customer.class);
        System.out.println(customer2);
        Address shippingaddress = context.getBean("shipping_address",Address.class);
        System.out.println(shippingaddress);*/
       /* Customer customer5 = context.getBean("customer5",Customer.class);
        System.out.println(customer5);*/
       /* Product product = context.getBean("product1",Product.class);
        System.out.println(product);*/
        Order order=context.getBean("order1Details",Order.class );
        System.out.println(order);
        /*Product product = context.getBean("product2",Product.class);
        System.out.println(product);*/
        Product product1 = context.getBean("product3",Product.class);
        System.out.println(product1);
    }
}
