package com.ticket.ticketingsystem.dto.webhook;

import java.math.BigDecimal;

public record WebhookOrder(
        BigDecimal amount,
        String currency,
        String description
) {
}
