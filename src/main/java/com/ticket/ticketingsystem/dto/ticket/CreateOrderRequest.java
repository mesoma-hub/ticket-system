package com.ticket.ticketingsystem.dto.ticket;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record CreateOrderRequest(
        UUID eventId,

        @Min(1)
        Long quantity
) {
}
