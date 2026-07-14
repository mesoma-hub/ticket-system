package com.ticket.ticketingsystem.dto.webhook;

import java.time.OffsetDateTime;

public record WebhookTransaction(
        String merchantCode,
        String paymentReference,
        String merchantReference,
        String sessionId,
        OffsetDateTime date
) {
}
