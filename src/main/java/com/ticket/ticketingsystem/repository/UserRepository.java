package com.ticket.ticketingsystem.repository;

import com.ticket.ticketingsystem.entity.ticket.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    UUID id(UUID id);
}
