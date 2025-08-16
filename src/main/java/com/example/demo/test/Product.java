package com.example.demo.test;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Product extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length = 150)
    private String name;

    @Column(nullable=false)
    private Long price; // 원화 기준

    @Column(length = 1000)
    private String description;

    @Column(nullable=false)
    private Integer stock; // 재고 수량

    @Column(nullable=false)
    private Boolean active;
}