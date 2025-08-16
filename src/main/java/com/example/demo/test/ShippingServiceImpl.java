package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShippingServiceImpl implements ShippingService {
    private final ShippingClient client;

    @Override
    public ShippingStatus track(String carrier, String trackingNumber) {
        return client.track(carrier, trackingNumber);
    }
}