package com.ticket.ticketingsystem.exception;

import org.springframework.web.client.RestClientException;

public class PaymentGatewayException extends RuntimeException {

    public PaymentGatewayException(String message) {
        super(message);
    }

    public PaymentGatewayException(String message, RestClientException cause) {
        super(message, cause);
    }

    public PaymentGatewayException(String message, Throwable cause) {
        super(message, cause);
    }
}