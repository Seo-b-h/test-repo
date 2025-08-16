package com.example.demo.test;


import java.util.List;

public interface OrderService {
    OrderDtos.Response create(Long memberId, OrderDtos.Create req);
    OrderDtos.Response get(Long memberId, Long orderId);
    List<OrderDtos.Response> list(Long memberId);
    OrderDtos.Response cancel(Long memberId, Long orderId);
}