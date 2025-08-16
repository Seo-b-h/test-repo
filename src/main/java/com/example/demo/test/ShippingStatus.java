package com.example.demo.test;

public record ShippingStatus(String trackingNumber, String carrier, String status, String lastLocation) {}