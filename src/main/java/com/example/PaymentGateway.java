package com.example;

public interface PaymentGateway {
    boolean charge(String customerId, double amount);
}