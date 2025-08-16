package com.example.demo.test;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private Order order;

    @Column(nullable = false)
    private Long amount;

    @Column(nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(length = 40)
    private String method; // CARD, VBANK, KAKAOPAY 등

    @Column(length = 100, unique = true)
    private String transactionId;

    private LocalDateTime approvedAt;

    public enum Status { PENDING, AUTHORIZED, CAPTURED, CANCELED, FAILED }
}