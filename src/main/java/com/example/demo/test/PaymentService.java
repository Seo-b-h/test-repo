package com.example.demo.test;

public interface PaymentService {
    PaymentDtos.Response initiate(PaymentDtos.Create req);
    PaymentDtos.Response capture(Long paymentId);
    PaymentDtos.Response cancel(Long paymentId);
    PaymentDtos.Response get(Long paymentId);
}