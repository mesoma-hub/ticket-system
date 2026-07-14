package com.ticket.ticketingsystem.service.payment;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ticket.ticketingsystem.config.PelPayProperties;
import com.ticket.ticketingsystem.dto.webhook.WebhookNotification;
import com.ticket.ticketingsystem.exception.InvalidWebhookException;
import com.ticket.ticketingsystem.service.interfaces.payment.WebhookValidator;
import com.ticket.ticketingsystem.service.security.CryptoUtility;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PelpayWebhookValidator implements WebhookValidator {
    private final PelPayProperties pelPayProperties;
    private final CryptoUtility crypto;
    private final ObjectMapper objectMapper;

    @Override
    public void validate(WebhookNotification notification) {
        String merchantCode = notification.transaction().merchantCode();

        try {
            // decrypt notification.hash
            String decrypted = crypto.decrypt(
                    notification.hash(),
                    pelPayProperties.integrationKey(),
                    merchantCode
                    );

            log.info("Decrypted webhook hash: {}", decrypted);
            // compare values
            // NB: When decrypted, compare with the other properties sent in the webhook

            // throw InvalidWebhookException
        } catch (Exception e) {
            log.error("Unable to decrypt webhook", e);
            throw new InvalidWebhookException("Invalid webhook payload");
        }
    }
}
