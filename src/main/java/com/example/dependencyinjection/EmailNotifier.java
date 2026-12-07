package com.example.dependencyinjection;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("email")
// active when spring.profiles.active=email
public class EmailNotifier implements Notifier {
    @Override
    public void send(String to, String message) {
        System.out.println("Email -> " + to + " :: " + message);
    }
}
