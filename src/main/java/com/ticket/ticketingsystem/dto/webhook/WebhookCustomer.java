package com.ticket.ticketingsystem.dto.webhook;

public record WebhookCustomer(
        AccountData account,
        CardData card,
        UssdData ussd
) {
}
