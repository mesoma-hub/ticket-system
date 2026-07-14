package com.ticket.ticketingsystem.repository;

import com.ticket.ticketingsystem.entity.ticket.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
    Optional<Order> findByOrderReference(String orderReference);
}
