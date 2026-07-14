package com.ticket.ticketingsystem.dto.webhook;

public record AccountData(
        String name,
        String virtualAccountNumber,
        String bank,
        String senderBankCode,
        String senderBankName,
        String senderAccountNumber,
        String senderName
) {
}
