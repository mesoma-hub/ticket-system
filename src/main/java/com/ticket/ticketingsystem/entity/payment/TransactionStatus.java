package com.ticket.ticketingsystem.entity.payment;

public enum TransactionStatus {
    PENDING,
    PROCESSING,
    AUTH_SETUP,
    SECURE_3D,
    OTP,
    REDIRECT,
    CALLBACK_LISTEN,
    SUCCESSFUL,
    FAILED
}
