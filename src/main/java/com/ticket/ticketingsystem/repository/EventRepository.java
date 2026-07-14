package com.ticket.ticketingsystem.repository;

import com.ticket.ticketingsystem.entity.ticket.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {

}
