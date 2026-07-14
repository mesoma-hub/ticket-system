package com.ticket.ticketingsystem.repository;

import com.ticket.ticketingsystem.entity.payment.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    Optional<Transaction> findByMerchantReference(String merchantReference);

    Optional<Transaction> findByAdviceReference(String adviceReference);

    Optional<Transaction> findByPaymentReference(String paymentReference);
}
