package com.example.demo.test;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface SalesReportRepository extends JpaRepository<Order, Long> {

    @Query("""
           select count(o), coalesce(sum(o.totalPrice),0)
           from Order o
           where o.status = com.example.demo.test.Order.OrderStatus.PAID
             and o.createdAt between :from and :to
           """)
    Object[] aggregate(LocalDateTime from, LocalDateTime to);

    @Query("""
           select oi.product.id, oi.product.name, sum(oi.quantity), sum(oi.quantity * oi.unitPrice)
           from Order o join o.items oi
           where o.status = com.example.demo.test.Order.OrderStatus.PAID
             and o.createdAt between :from and :to
           group by oi.product.id, oi.product.name
           order by sum(oi.quantity * oi.unitPrice) desc
           """)
    List<Object[]> topItems(LocalDateTime from, LocalDateTime to);
}