package com.ticket.ticketingsystem.service.payment;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ticket.ticketingsystem.dto.webhook.WebhookNotification;
import com.ticket.ticketingsystem.entity.payment.WebhookEvent;
import com.ticket.ticketingsystem.entity.payment.WebhookStatus;
import com.ticket.ticketingsystem.repository.WebhookEventRepository;
import com.ticket.ticketingsystem.service.interfaces.payment.PaymentWebhookService;
import com.ticket.ticketingsystem.service.interfaces.payment.WebhookValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentWebhookServiceImpl implements PaymentWebhookService {
    private final WebhookEventRepository webhookEventRepository;
    private final ObjectMapper objectMapper;
    private final WebhookValidator webhookValidator;

    // Notice we're not processing it yet. We're simply storing it.
    // This gives us: audit trail, debugging, replay capability
    // This is how payment systems are typically built.
    @Transactional
    @Override
    public void process(WebhookNotification notification) {
        String payload = serialize(notification);
        log.info("Webhook payload: {}", payload);

        WebhookEvent webhookEvent = WebhookEvent.builder()
                .payload(payload)
                .status(WebhookStatus.RECEIVED)
                .build();

        // Save webhook
        webhookEventRepository.save(webhookEvent);

        // Decrypt pelpay hash
        webhookValidator.validate(notification);

        // Deserialize JSON

        // Extract paymentReference

        // Verify with PelPay

        // Find Transaction

        // Update Transaction

        // Update Order

        // Generate Tickets

        // Mark webhook processed
    }

    private String serialize(WebhookNotification notification) {
        try {
            return objectMapper.writeValueAsString(notification);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Unable to serialize webhook payload", e);
        }
    }
}
