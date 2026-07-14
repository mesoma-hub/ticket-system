package com.ticket.ticketingsystem.dto.webhook;

public record UssdData(
        String name,
        String ussdCode,
        String senderPhoneNumber
) {
}
