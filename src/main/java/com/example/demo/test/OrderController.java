package com.example.demo.test;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    private Long mockMemberId() { return 1L; }

    @PostMapping
    public ApiResponse<OrderDtos.Response> create(@RequestBody OrderDtos.Create req) {
        return ApiResponse.ok(service.create(mockMemberId(), req));
    }

    @GetMapping("/{orderId}")
    public ApiResponse<OrderDtos.Response> get(@PathVariable Long orderId) {
        return ApiResponse.ok(service.get(mockMemberId(), orderId));
    }

    @GetMapping
    public ApiResponse<List<OrderDtos.Response>> list() {
        return ApiResponse.ok(service.list(mockMemberId()));
    }

    @PostMapping("/{orderId}/cancel")
    public ApiResponse<OrderDtos.Response> cancel(@PathVariable Long orderId) {
        return ApiResponse.ok(service.cancel(mockMemberId(), orderId));
    }
}