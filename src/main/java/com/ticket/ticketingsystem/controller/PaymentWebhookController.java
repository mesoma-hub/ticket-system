package com.ticket.ticketingsystem.controller;

import com.ticket.ticketingsystem.dto.webhook.WebhookNotification;
import com.ticket.ticketingsystem.dto.webhook.WebhookResponse;
import com.ticket.ticketingsystem.service.interfaces.payment.PaymentWebhookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/payments")
@RequiredArgsConstructor
public class PaymentWebhookController {
    private final PaymentWebhookService paymentWebhookService;

    @PostMapping("/webhook")
    public ResponseEntity<WebhookResponse> webhook(@RequestBody WebhookNotification notification) {
        paymentWebhookService.process(notification);

        return ResponseEntity.ok(WebhookResponse.success());
    }
}
