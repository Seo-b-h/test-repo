package com.example.demo.test;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch = FetchType.LAZY)
    private Order order;

    @ManyToOne(optional=false, fetch = FetchType.LAZY)
    private Product product;

    @Column(nullable=false)
    private Integer quantity;

    @Column(nullable=false)
    private Long unitPrice;
}