package com.ticket.ticketingsystem.dto.payment;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record VerifyPaymentData(
        String merchantCode,
        String paymentReference,
        String merchantReference,
        BigDecimal amountCollected,
        BigDecimal amount,
        String callBackUrl,
        String processorCode,
        String transactionStatus,
        String currencyCode,
        String narration,
        String message,
        String customerName,
        OffsetDateTime paymentDate
) {
}
