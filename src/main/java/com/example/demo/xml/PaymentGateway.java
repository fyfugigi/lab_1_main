package com.example.demo.xml;

public class PaymentGateway {
    private final String provider;
    private final String apiKey;
    private String currency;

    // DI через constructor
    public PaymentGateway(String provider, String apiKey) {
        this.provider = provider;
        this.apiKey = apiKey;
    }

    // DI через setter
    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String pay(double amount) {
        return "Paid " + amount + " " + currency + " via " + provider + " (apiKey=" + apiKey + ")";
    }
}
