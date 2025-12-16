package com.example.demo.xml;

public class PaymentGateway {
    private final String provider;
    private final String apiKey;
    private String currency;

    public PaymentGateway(String provider, String apiKey) {
        this.provider = provider;
        this.apiKey = apiKey;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    // init method
    public void init() {
        System.out.println("[PaymentGateway] init: provider=" + provider + ", currency=" + currency);
    }

    // destroy method
    public void destroy() {
        System.out.println("[PaymentGateway] destroy: provider=" + provider);
    }

    public String pay(double amount) {
        return "Paid " + amount + " " + currency + " via " + provider + " (apiKey=" + apiKey + ")";
    }
}
