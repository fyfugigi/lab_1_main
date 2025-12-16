package com.example.demo.config;

import com.example.demo.xml.PaymentGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean(name = "monoGateway", initMethod = "init", destroyMethod = "destroy")
    public PaymentGateway monoGateway(
            @Value("${payment.provider}") String provider,
            @Value("${payment.apiKey}") String apiKey,
            @Value("${payment.currency}") String currency
    ) {
        PaymentGateway pg = new PaymentGateway(provider, apiKey);
        pg.setCurrency(currency);
        return pg;
    }
    //створює екземпляр для використання в  додатку
    @Bean(name = "backupGateway", initMethod = "init", destroyMethod = "destroy")
    public PaymentGateway backupGateway(
            @Value("${payment2.provider}") String provider,
            @Value("${payment2.apiKey}") String apiKey,
            @Value("${payment2.currency}") String currency
    ) {
        PaymentGateway pg = new PaymentGateway(provider, apiKey);
        pg.setCurrency(currency);
        return pg;
    }
}
