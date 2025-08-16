package com.example.demo.test;

public interface ShippingClient {
    ShippingStatus track(String carrierCode, String trackingNumber);
}