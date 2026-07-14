package com.ticket.ticketingsystem.dto.auth;

import lombok.Builder;

@Builder
public record CustomerRequest(
        String customerId,

        String customerLastName,

        String customerFirstName,

        String customerEmail,

        String customerPhoneNumber,

        String customerAddress,

        String customerCity,

        String customerStateCode,

        String customerPostalCode,

        String customerCountryCode

) {
}
