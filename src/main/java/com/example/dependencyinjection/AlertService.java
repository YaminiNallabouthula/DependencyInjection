package com.example.dependencyinjection;

import org.springframework.stereotype.Service;

@Service
public class AlertService {
    private final Notifier notifier;

    AlertService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void notifyOrderPlaced(String userContact, String orderId) {
        notifier.send(userContact, "Your order " + orderId + " has been placed.");
    }
}
