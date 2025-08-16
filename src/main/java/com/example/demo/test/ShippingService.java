package com.example.demo.test;

public interface ShippingService {
    ShippingStatus track(String carrier, String trackingNumber);
}