package com.ticket.ticketingsystem.service.interfaces.payment;

import com.ticket.ticketingsystem.dto.webhook.WebhookNotification;

public interface WebhookValidator {
    void validate(WebhookNotification notification);
}
