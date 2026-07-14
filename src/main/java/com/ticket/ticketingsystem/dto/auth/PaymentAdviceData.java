package com.ticket.ticketingsystem.dto.auth;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record PaymentAdviceData(
        String currency,

        String adviceReference,

        String merchantRef,

        BigDecimal amount,

        String narration,

        String customerId,

        BigDecimal charge,

        String status,

        String customerFullName,

        String merchantName,

        String paymentUrl,

        List<String> channels,

        List<String> channel,

        BigDecimal customerCharge,

        BigDecimal merchantCharge,

        BigDecimal vatCharge
) {
}
