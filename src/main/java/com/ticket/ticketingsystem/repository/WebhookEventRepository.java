package com.ticket.ticketingsystem.repository;

import com.ticket.ticketingsystem.entity.payment.WebhookEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WebhookEventRepository extends JpaRepository<WebhookEvent, UUID> {
}
