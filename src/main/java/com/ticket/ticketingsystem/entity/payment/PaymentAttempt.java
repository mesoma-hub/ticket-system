package com.ticket.ticketingsystem.entity.payment;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payment_attempts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentAttempt {
    @Id
    @UuidGenerator
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;

    @Column(nullable = false)
    private int attemptNumber;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private PaymentChannel channel;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private TransactionStatus status;

    //@Column(length = 10000)
    @Lob
    private String requestPayload;

    //@Column(length = 10000)
    @Lob
    private String responsePayload;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
