package com.example.demo.test;

public interface PaymentProviderClient {
    String authorize(Long amount, String method); // returns transactionId
    void capture(String transactionId);
    void cancel(String transactionId);
}