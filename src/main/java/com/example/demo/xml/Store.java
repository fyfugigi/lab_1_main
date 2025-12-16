package com.example.demo.xml;

public class Store {
    private final String name;
    private final OrderManager orderManager;
    private String city;

    // DI через constructor
    public Store(String name, OrderManager orderManager) {
        this.name = name;
        this.orderManager = orderManager;
    }

    // DI через setter
    public void setCity(String city) {
        this.city = city;
    }

    public void printDemo() {
        System.out.println("Store: " + name + " (" + city + ")");
        System.out.println(orderManager.createOrder("Laptop", 25000));
    }
}
