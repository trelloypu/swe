// Updated to demonstrate automatic CI testing
package com.example;

public class OrderService {

    private final PaymentGateway gateway;

    public OrderService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public String checkout(String customerId, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be positive"
            );
        }

        boolean success = gateway.charge(customerId, amount);

        return success ? "PAID" : "FAILED";
    }
}
