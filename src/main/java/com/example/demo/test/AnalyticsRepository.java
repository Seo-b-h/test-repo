package com.example.demo.test;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.time.LocalDateTime;
import java.util.List;

public interface AnalyticsRepository extends Repository<Order, Long> {

    @Query("""
           select function('date', o.createdAt) as d, coalesce(sum(o.totalPrice),0)
           from Order o
           where o.status = com.example.demo.test.Order.OrderStatus.PAID
             and o.createdAt between :from and :to
           group by function('date', o.createdAt)
           order by function('date', o.createdAt)
           """)
    List<Object[]> revenueByDay(LocalDateTime from, LocalDateTime to);

    @Query("""
           select function('date', o.createdAt) as d, count(o)
           from Order o
           where o.createdAt between :from and :to
           group by function('date', o.createdAt)
           order by function('date', o.createdAt)
           """)
    List<Object[]> ordersByDay(LocalDateTime from, LocalDateTime to);

    @Query("""
           select oi.product.id, oi.product.name, sum(oi.quantity) as qty, sum(oi.quantity*oi.unitPrice) as amount
           from Order o join o.items oi
           where o.status = com.example.demo.test.Order.OrderStatus.PAID
             and o.createdAt between :from and :to
           group by oi.product.id, oi.product.name
           order by amount desc
           """)
    List<Object[]> topProducts(LocalDateTime from, LocalDateTime to);
}