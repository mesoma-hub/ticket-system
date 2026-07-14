package com.ticket.ticketingsystem.gateway.auth;

import com.ticket.ticketingsystem.config.PelPayProperties;
import com.ticket.ticketingsystem.dto.auth.LoginRequest;
import com.ticket.ticketingsystem.dto.auth.LoginResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
@RequiredArgsConstructor
public class PelPayAuthenticationGateway implements AuthenticationGateway {

    private final RestClient pelPayRestClient;
    private final PelPayProperties pelPayProperties;

    @Override
    public LoginResponse authenticate() {
        LoginRequest request = LoginRequest.builder()
                .clientId(pelPayProperties.clientId())
                .clientSecret(pelPayProperties.clientSecret())
                .build();

        LoginResponse body = pelPayRestClient
                .post()
                .uri("/api/Account/login")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(LoginResponse.class);

        log.debug("Login Response: {}", body);
        return body;

    }
}
