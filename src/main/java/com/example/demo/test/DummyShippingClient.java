package com.example.demo.test;

import org.springframework.stereotype.Component;

@Component
public class DummyShippingClient implements ShippingClient {
    @Override
    public ShippingStatus track(String carrierCode, String trackingNumber) {
        // 실제로는 RestTemplate/WebClient로 외부 API 호출
        return new ShippingStatus(trackingNumber, carrierCode, "IN_TRANSIT", "Seoul Hub");
    }
}