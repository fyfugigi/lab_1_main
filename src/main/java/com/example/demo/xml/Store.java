package com.example.demo.xml;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Store {
    private final String name;
    private final OrderManager orderManager;
    private String city;

    // DI через constructor + @Value
    public Store(
            @Value("${store.name}") String name,
            OrderManager orderManager
    ) {
        this.name = name;
        this.orderManager = orderManager;
    }

    // DI через setter + @Value
    @Value("${store.city}")
    public void setCity(String city) {
        this.city = city;
    }

    @PostConstruct
    public void init() {
        System.out.println("[Store] init: " + name + " (" + city + ")");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("[Store] destroy: " + name);
    }

    public void printDemo() {
        System.out.println("Store: " + name + " (" + city + ")");
        System.out.println(orderManager.createOrder("Laptop", 25000));
    }
}
