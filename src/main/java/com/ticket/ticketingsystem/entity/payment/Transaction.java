package com.ticket.ticketingsystem.entity.payment;

import com.ticket.ticketingsystem.entity.ticket.Order;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "transactions",
        indexes = {
                @Index(name = "idx_payment_reference", columnList = "payment_reference"),
                @Index(name = "idx_merchant_reference", columnList = "merchant_reference"),
                @Index(name = "idx_advice_reference", columnList = "advice_reference")
        }
)
@Entity
public class Transaction {
    @Id
    @UuidGenerator
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "merchant_reference", nullable = false, unique = true)
    private String merchantReference;

    @Column(name = "advice_reference", unique = true)
    private String adviceReference;

    @Column(name = "payment_reference", unique = true)
    private String paymentReference;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TransactionStatus status;

    private String customerName;

    @Column(nullable = false)
    private String customerEmail;

    @Column(length = 50)
    private String customerPhone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id",  nullable = false)
    private Order order;

    @Builder.Default
    @OneToMany(mappedBy = "transaction")
    private List<WebhookEvent> webhookEvents = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "transaction")
    private List<PaymentAttempt> attempts = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private PaymentChannel paymentChannel;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
