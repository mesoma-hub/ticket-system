package com.ticket.ticketingsystem.util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class ReferenceGenerator {
    public String generateOrderReference() {
        return "ORD-" +
                LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                "-" +
                UUID.randomUUID().toString().substring(0, 8);
    }

    public String generateMerchantReference() {
        return "MRC-%s".formatted(UUID.randomUUID().toString());
    }
}
