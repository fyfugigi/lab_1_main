package com.example.demo.xml;

public class OrderManager {
    private PaymentGateway paymentGateway;

    // DI через setter
    public void setPaymentGateway(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public String createOrder(String productName, double price) {
        return "Order '" + productName + "': " + paymentGateway.pay(price);
    }
}
