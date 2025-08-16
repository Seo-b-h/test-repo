package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/shipping")
public class ShippingController {

    private final ShippingService service;

    @GetMapping("/track")
    public ApiResponse<ShippingStatus> track(
            @RequestParam String carrier,
            @RequestParam String trackingNumber) {
        return ApiResponse.ok(service.track(carrier, trackingNumber));
    }
}