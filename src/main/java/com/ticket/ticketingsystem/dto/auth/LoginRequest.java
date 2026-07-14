package com.ticket.ticketingsystem.dto.auth;

import lombok.Builder;

@Builder
public record LoginRequest(String clientId, String clientSecret) {
}
