package com.ticket.ticketingsystem.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "pelpay")
public record PelPayProperties(
        @NotBlank
        String baseUrl,
        @NotBlank
        String clientId,
        @NotBlank
        String clientSecret,
        @NotBlank
        String integrationKey,
        @NotBlank
        String merchantDescriptor,
        @NotBlank
        String callbackUrl,
        @NotBlank
        String notificationUrl,
        @NotBlank
        String currency) {
}
