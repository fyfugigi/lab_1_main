package com.example.demo.xml;

import org.springframework.beans.factory.InitializingBean;

public class DemoRunner implements InitializingBean {
    private Store store;

    // setter DI
    public void setStore(Store store) {
        this.store = store;
    }

    @Override
    public void afterPropertiesSet() {
        store.printDemo();
    }
}
