package com.ticket.ticketingsystem.dto.payment;

public record VerifyPaymentResponse(boolean requestSuccessful,
                                    VerifyPaymentData responseData,
                                    String message,
                                    String responseCode) {
}
