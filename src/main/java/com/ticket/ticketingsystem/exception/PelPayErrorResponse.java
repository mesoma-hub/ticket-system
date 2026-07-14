package com.ticket.ticketingsystem.exception;

public record PelPayErrorResponse(
        boolean requestSuccessful,
        String message,
        String responseCode
) {
}
