package com.cognizant.paymentservice.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ThirdPartyPaymentService {

    private final Random random = new Random();

    public String processPayment() throws InterruptedException {

        Thread.sleep(5000);

        if (random.nextBoolean()) {
            throw new RuntimeException("Third-party payment gateway is unavailable.");
        }

        return "Payment processed successfully.";
    }
}