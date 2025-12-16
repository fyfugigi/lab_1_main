package com.example.demo.xml;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderManager {
    private PaymentGateway paymentGateway;

    // Автоматично підключає залежність через сеттер
    @Autowired
    public void setPaymentGateway(@Qualifier("monoGateway") PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public String createOrder(String productName, double price) {
        return "Order '" + productName + "': " + paymentGateway.pay(price);
    }
}
