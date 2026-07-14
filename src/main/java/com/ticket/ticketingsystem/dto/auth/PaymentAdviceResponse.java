package com.ticket.ticketingsystem.dto.auth;

public record PaymentAdviceResponse(
        boolean requestSuccessful,
        PaymentAdviceData responseData) {}
