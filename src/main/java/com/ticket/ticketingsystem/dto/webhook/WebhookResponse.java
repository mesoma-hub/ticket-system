package com.ticket.ticketingsystem.dto.webhook;

public record WebhookResponse(
        String status,
        String message
) {
    public static WebhookResponse success() {
        return new WebhookResponse(
                "success",
                "Webhook Notification Successful"
        );
    }

    public static WebhookResponse failed(String message) {
        return new WebhookResponse(
                "failed",
                message
        );
    }
}
