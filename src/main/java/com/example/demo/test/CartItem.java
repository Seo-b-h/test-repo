package com.example.demo.test;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"memberId","product_id"}))
public class CartItem extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long memberId; // 로그인 사용자 식별자 (JWT sub 등 매핑)

    @ManyToOne(fetch = FetchType.LAZY, optional=false)
    private Product product;

    @Column(nullable=false)
    private Integer quantity;
}