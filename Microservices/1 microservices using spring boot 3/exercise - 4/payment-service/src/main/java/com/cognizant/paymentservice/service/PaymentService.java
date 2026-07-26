package com.cognizant.paymentservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger logger =
            LoggerFactory.getLogger(PaymentService.class);

    private final ThirdPartyPaymentService thirdPartyPaymentService;

    public PaymentService(ThirdPartyPaymentService thirdPartyPaymentService) {
        this.thirdPartyPaymentService = thirdPartyPaymentService;
    }

    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public String makePayment() throws InterruptedException {

        return thirdPartyPaymentService.processPayment();
    }

    public String paymentFallback(Exception ex) {

        logger.error("Fallback executed: {}", ex.getMessage());

        return "Payment service is temporarily unavailable. Please try again later.";
    }
}