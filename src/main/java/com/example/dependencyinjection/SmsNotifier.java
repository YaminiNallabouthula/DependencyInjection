package com.example.dependencyinjection;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("sms")
public class SmsNotifier implements Notifier {
    @Override
    public void send(String to, String message) {
        System.out.println("SMS -> " + to + " :: " + message);
    }
}
