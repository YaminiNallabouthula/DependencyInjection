package com.example.dependencyinjection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DependencyInjectionApplication {

    public static void main(String[] args) {

        var ctx = SpringApplication.run(DependencyInjectionApplication.class, args);
        ctx.getBean(AlertService.class).notifyOrderPlaced("user@example.com", "ORD-9081");
    }

}
