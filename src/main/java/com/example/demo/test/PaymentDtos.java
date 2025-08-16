package com.example.demo.test;

public class PaymentDtos {
    public record Create(Long orderId, String method) {}
    public record Response(Long id, Long orderId, Long amount, String status, String method, String transactionId) {}
}