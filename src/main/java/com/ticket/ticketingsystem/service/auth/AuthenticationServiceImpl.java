package com.ticket.ticketingsystem.service.auth;

import com.ticket.ticketingsystem.gateway.auth.AuthenticationGateway;
import com.ticket.ticketingsystem.dto.auth.LoginResponse;
import com.ticket.ticketingsystem.service.interfaces.auth.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final TokenManager tokenManager;
    private final AuthenticationGateway authenticationGateway;

    @Override
    public String getAccessToken() {
        if (tokenManager.hasValidToken()) {
            return tokenManager.getToken();
        }

        LoginResponse loginResponse = authenticationGateway.authenticate();

        /*
         * If PelPay doesn't provide an expiry,
         * we'll temporarily cache it for 50 minutes.
         * Replace this with the actual expiry if the API returns one.
         */
        tokenManager.saveToken(
                loginResponse.accessToken(),
                Instant.now().plus(loginResponse.expiresIn(), ChronoUnit.SECONDS)
        );

        return loginResponse.accessToken();
    }
}
