package com.example.demo.test;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DummyPaymentProviderClient implements PaymentProviderClient {
    @Override public String authorize(Long amount, String method) { return "TID-" + UUID.randomUUID(); }
    @Override public void capture(String transactionId) { /* 외부 연동 자리 */ }
    @Override public void cancel(String transactionId) { /* 외부 연동 자리 */ }
}