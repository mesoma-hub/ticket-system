package com.ticket.ticketingsystem.dto.auth;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record PaymentAdviceRequest(
        BigDecimal amount,

        String currency,

        String merchantRef,

        String narration,

        String callBackUrl,

        String splitCode,

        boolean shouldTokenizeCard,

        CustomerRequest customer,

        String integrationKey,

        String notificationUrl,

        Integer mcc,

        String merchantDescriptor,

        List<String> channels
) {
}
