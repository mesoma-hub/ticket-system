package com.ticket.ticketingsystem.dto.webhook;

public record CardData(
        String name,
        String processor,
        String senderCardNumber,
        String senderName
) {
}
