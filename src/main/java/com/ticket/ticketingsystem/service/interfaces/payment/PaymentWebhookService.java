package com.ticket.ticketingsystem.service.interfaces.payment;

import com.ticket.ticketingsystem.dto.webhook.WebhookNotification;

public interface PaymentWebhookService {
// Notice something: We're not accepting a DTO yet Why?
// Because we still don't know PelPay's webhook payload. Instead, we store the raw payload exactly as received.
//This is a common enterprise pattern.
    void process(WebhookNotification notification);
}
