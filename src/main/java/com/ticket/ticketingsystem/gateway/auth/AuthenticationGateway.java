package com.ticket.ticketingsystem.gateway.auth;

import com.ticket.ticketingsystem.dto.auth.LoginResponse;

public interface AuthenticationGateway {
    LoginResponse authenticate();
}
