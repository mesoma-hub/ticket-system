package com.ticket.ticketingsystem.dto.webhook;

public record WebhookNotification(
        String hash,
        WebhookTransaction transaction,

        WebhookCustomer customer,

        WebhookOrder order,

        String message,

        String code

) {
}
