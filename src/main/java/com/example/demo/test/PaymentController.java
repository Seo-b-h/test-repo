package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService service;

    @PostMapping
    public ApiResponse<PaymentDtos.Response> initiate(@RequestBody PaymentDtos.Create req) {
        return ApiResponse.ok(service.initiate(req));
    }

    @PostMapping("/{id}/capture")
    public ApiResponse<PaymentDtos.Response> capture(@PathVariable Long id) {
        return ApiResponse.ok(service.capture(id));
    }

    @PostMapping("/{id}/cancel")
    public ApiResponse<PaymentDtos.Response> cancel(@PathVariable Long id) {
        return ApiResponse.ok(service.cancel(id));
    }

    @GetMapping("/{id}")
    public ApiResponse<PaymentDtos.Response> get(@PathVariable Long id) {
        return ApiResponse.ok(service.get(id));
    }
}