package com.example.demo.xml;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {
    private final Store store;

    public DemoRunner(Store store) {
        this.store = store;
    }

    @Override
    public void run(String... args) {
        store.printDemo();
    }
}
