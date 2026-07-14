package com.ticket.ticketingsystem.service.auth;

import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TokenManager {
    private String accessToken;

    private Instant expiresAt;

    public boolean hasValidToken() {
        return accessToken != null
                && expiresAt != null
                && Instant.now().isBefore(expiresAt);
    }

    public String getToken() {
        return accessToken;
    }

    public void saveToken(String token, Instant expiry) {
        this.accessToken = token;
        this.expiresAt = expiry;
    }

    public void clear() {
        accessToken = null;
        expiresAt = null;
    }
}
