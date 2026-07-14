package com.ticket.ticketingsystem.entity.payment;

public enum PaymentChannel {
    CARD("Card"),
    BANK_TRANSFER("BankTransfer"),
    USSD("USSD"),;
    private final String value;

    PaymentChannel(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
