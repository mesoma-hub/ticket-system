package com.ticket.ticketingsystem.dto.ticket;


public record CreateOrderResponse(
        String orderReference,

        String paymentReference,

        String paymentUrl) {
}
